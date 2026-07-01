package de.hsrm.mi.enia.mp3player.business;

import java.util.concurrent.ThreadLocalRandom;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import de.hsrm.mi.eibo.simpleplayer.SimpleAudioPlayer;
import de.hsrm.mi.eibo.simpleplayer.SimpleMinim;
import de.hsrm.mi.enia.mp3player.model.Playlist;
import de.hsrm.mi.enia.mp3player.model.Track;

public class MP3Player {
	public enum PlayerState {
		STOPPED,
		PLAYING,
		PAUSED
	}

	private static final float MIN_GAIN_DB = -80.0f;
	private static final float MAX_GAIN_DB = 0.0f;

	private SimpleMinim minim;
	private SimpleAudioPlayer audioPlayer;
	private Thread playbackThread;
	private volatile boolean abortPlayback = false;
	private int playbackToken = 0;

	private Playlist aktPlaylist;
	private int currentIndex = 0;
	private boolean isShuffleOn = false;
	private boolean isRepeatOn = false;

	private final ObjectProperty<Track> currentTrackProperty = new SimpleObjectProperty<>(null);
	private final ObjectProperty<PlayerState> playerStateProperty = new SimpleObjectProperty<>(PlayerState.STOPPED);

	public MP3Player() {
		this.minim = new SimpleMinim();
	}

	public void play() {
		stopCurrentPlayback();

		if (aktPlaylist != null && aktPlaylist.numberOfTracks() > 0) {
			Track currentTrack = aktPlaylist.getTrack(currentIndex);
			currentTrackProperty.set(currentTrack);
			String soundFile = currentTrack.getFilePath();
			SimpleAudioPlayer player = minim.loadMP3File(soundFile);
			audioPlayer = player;
			startPlayback(player);
			playerStateProperty.set(PlayerState.PLAYING);
			System.out.println("Now playing: " + soundFile);
		} else {
			System.out.println("No playlist loaded or playlist is empty.");
		}
	}

	public void resume() {
		if (audioPlayer != null) {
			startPlayback(audioPlayer);
			playerStateProperty.set(PlayerState.PLAYING);
		} else {
			System.out.println("No song is loaded. Please enter a song's name.");
		}

	}

	public void pause() {
		if (audioPlayer != null && audioPlayer.isPlaying()) {
			abortPlayback = true;
			audioPlayer.pause();
			playerStateProperty.set(PlayerState.PAUSED);
			System.out.println("Playback paused.");
		} else {
			System.out.println("No song to be paused!");
		}
	}

	public void stop() {
		if (audioPlayer != null) {
			abortPlayback = true;
			audioPlayer.pause();
			audioPlayer = null;
			playerStateProperty.set(PlayerState.STOPPED);
			System.out.println("Playback stopped.");
		} else {
			System.out.println("No song to be stopped!");
		}
	}

	public void volume(float value) {
		if (audioPlayer != null) {
			if (value <= 0.0f) {
				audioPlayer.setGain(MIN_GAIN_DB);
				System.out.println("Volume set to minimum (muted).");
			} else if (value >= 1.0f) {
				audioPlayer.setGain(MAX_GAIN_DB);
				System.out.println("Volume set to maximum (100%).");
			} else {
				float dB = 20 * (float) Math.log10(value);
				audioPlayer.setGain(dB);
				System.out.println("Volume set to " + (int) (value * 100) + "%.");
			}
		} else {
			System.out.println("No song is loaded. Please load a song first.");
		}
	}

	public void setPlaylist(Playlist akPlaylist) {
		this.aktPlaylist = akPlaylist;
		this.currentIndex = 0;
		if (aktPlaylist != null && aktPlaylist.numberOfTracks() > 0) {
			currentTrackProperty.set(aktPlaylist.getTrack(currentIndex));
		} else {
			currentTrackProperty.set(null);
		}
	}

	public void skip() {
		if (aktPlaylist == null || aktPlaylist.numberOfTracks() == 0) {
			System.out.println("No playlist loaded or playlist is empty.");
			return;
		}

		boolean wasPlaying = isPlaying();
		if (!wasPlaying) {
			stopCurrentPlayback();
			audioPlayer = null;
		}

		if (isShuffleOn) {
			currentIndex = getShuffleNextIndex();
		} else if (currentIndex < aktPlaylist.numberOfTracks() - 1) {
			currentIndex++;
		} else if (isRepeatOn) {
			currentIndex = 0;
		} else {
			System.out.println("Already at the last track.");
			return;
		}

		// Update currentTrackProperty for paused state
		if (!wasPlaying && aktPlaylist != null && currentIndex >= 0 && currentIndex < aktPlaylist.numberOfTracks()) {
			currentTrackProperty.set(aktPlaylist.getTrack(currentIndex));
		}

		if (wasPlaying) {
			play();
		}
	}

	public void skipBack() {
		if (aktPlaylist == null || aktPlaylist.numberOfTracks() == 0) {
			System.out.println("No playlist loaded or playlist is empty.");
			return;
		}

		boolean wasPlaying = isPlaying();
		if (!wasPlaying) {
			stopCurrentPlayback();
			audioPlayer = null;
		}

		if (isShuffleOn) {
			currentIndex = getShuffleNextIndex();
		} else if (currentIndex > 0) {
			currentIndex--;
		} else if (isRepeatOn) {
			currentIndex = aktPlaylist.numberOfTracks() - 1;
		} else {
			System.out.println("Already at the first track.");
			return;
		}

		// Update currentTrackProperty for paused state
		if (!wasPlaying && aktPlaylist != null && currentIndex >= 0 && currentIndex < aktPlaylist.numberOfTracks()) {
			currentTrackProperty.set(aktPlaylist.getTrack(currentIndex));
		}

		if (wasPlaying) {
			play();
		}
	}

	public void shuffle() {
		isShuffleOn = !isShuffleOn;
		if (isShuffleOn) {
			System.out.println("Shuffle mode enabled.");
		} else {
			System.out.println("Shuffle mode disabled.");
		}
	}

	public void repeat() {
		isRepeatOn = !isRepeatOn;
		if (isRepeatOn) {
			System.out.println("Repeat mode enabled.");
		} else {
			System.out.println("Repeat mode disabled.");
		}
	}

	public void close() {
		stopCurrentPlayback();
		if (minim != null) {
			minim.stop();
			minim = null;
		}
	}

	public void resetToFirstTrack() {
		if (aktPlaylist == null || aktPlaylist.numberOfTracks() == 0) {
			System.out.println("No playlist loaded or playlist is empty.");
			return;
		}

		stopCurrentPlayback();
		currentIndex = 0;
		audioPlayer = null;

		if (aktPlaylist.numberOfTracks() > 0) {
			currentTrackProperty.set(aktPlaylist.getTrack(0));
			System.out.println("Reset to first track: " + aktPlaylist.getTrack(0).getTitle());
		}
	}

	public Track getCurrentTrack() {
		if (aktPlaylist != null && currentIndex >= 0 && currentIndex < aktPlaylist.numberOfTracks()) {
			return aktPlaylist.getTrack(currentIndex);
		}
		return null;
	}

	public boolean isPlaying() {
		return audioPlayer != null && audioPlayer.isPlaying();
	}

	public boolean isShuffleOn() {
		return isShuffleOn;
	}

	public boolean isRepeatOn() {
		return isRepeatOn;
	}

	public boolean hasLoadedTrack() {
		return audioPlayer != null;
	}

	public ReadOnlyObjectProperty<Track> currentTrackProperty() {
		return currentTrackProperty;
	}

	public ReadOnlyObjectProperty<PlayerState> playerStateProperty() {
		return playerStateProperty;
	}

	public int getCurrentPositionMillis() {
		if (audioPlayer != null) {
			return audioPlayer.position();
		}
		return 0;
	}

	public int getCurrentLengthMillis() {
		if (audioPlayer != null) {
			return audioPlayer.length();
		}
		Track track = getCurrentTrack();
		return track != null ? track.getDuration() * 1000 : 0;
	}

	private void stopCurrentPlayback() {
		abortPlayback = true;
		if (audioPlayer != null) {
			audioPlayer.pause();
		}
	}

	private void startPlayback(SimpleAudioPlayer player) {
		abortPlayback = false;
		int localToken = nextPlaybackToken();
		playbackThread = new Thread(() -> {
			player.play();
			if (!abortPlayback && isCurrentPlayback(localToken)) {
				boolean advanced = playNextAfterFinish();
				if (!advanced) {
					playerStateProperty.set(PlayerState.STOPPED);
				}
			}
		}, "mp3player-playback");
		playbackThread.setDaemon(true);
		playbackThread.start();
	}

	private synchronized int nextPlaybackToken() {
		playbackToken++;
		return playbackToken;
	}

	private synchronized boolean isCurrentPlayback(int token) {
		return playbackToken == token;
	}

	private boolean playNextAfterFinish() {
		if (aktPlaylist == null || aktPlaylist.numberOfTracks() == 0) {
			return false;
		}

		if (isShuffleOn) {
			currentIndex = getShuffleNextIndex();
			play();
			return true;
		}

		if (currentIndex < aktPlaylist.numberOfTracks() - 1) {
			currentIndex++;
			play();
			return true;
		}

		if (isRepeatOn) {
			currentIndex = 0;
			play();
			return true;
		}

		return false;
	}

	private int getShuffleNextIndex() {
		int total = aktPlaylist.numberOfTracks();
		if (total <= 1) {
			return currentIndex;
		}

		int nextIndex = ThreadLocalRandom.current().nextInt(total);
		while (nextIndex == currentIndex) {
			nextIndex = ThreadLocalRandom.current().nextInt(total);
		}
		return nextIndex;
	}

}
