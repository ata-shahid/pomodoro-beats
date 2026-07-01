package de.hsrm.mi.enia.mp3player.business;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

import com.mpatric.mp3agic.ID3v1;
import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.InvalidDataException;
import com.mpatric.mp3agic.Mp3File;
import com.mpatric.mp3agic.UnsupportedTagException;

import de.hsrm.mi.enia.mp3player.model.Playlist;
import de.hsrm.mi.enia.mp3player.model.Track;

public class PlaylistManager {

    public Playlist getAllTracks() {

        Playlist playlist = new Playlist("My Playlist");

        // Get the songs folder from the classpath
        URL songsURL = getClass().getClassLoader().getResource("songs");

        if (songsURL == null) {
            System.out.println("Songs folder not found in resources.");
            return playlist;
        }

        File musicFolder;
        try {
            musicFolder = new File(songsURL.toURI());
        } catch (URISyntaxException e) {

            musicFolder = new File(songsURL.getPath());
        }

        if (musicFolder.exists() && musicFolder.isDirectory()) {
            File[] files = musicFolder.listFiles();
            for (File file : files) {
                if (file.getName().toLowerCase().endsWith(".mp3")) {
                    Track track = createTrack(file);
                    if (track != null) {
                        playlist.addTrack(track);
                    }
                }
            }

        }

        return playlist;
    }

    public Track createTrack(File file) {

        try {
            Mp3File mp3File = new Mp3File(file);
            String filePath = file.getPath();
            String title = null;
            String artist = null;
            String albumTitle = null;
            int duration;

            if (mp3File.hasId3v2Tag()) {
                ID3v2 id3v2Tag = mp3File.getId3v2Tag();
                title = id3v2Tag.getTitle();
                artist = id3v2Tag.getArtist();
                albumTitle = id3v2Tag.getAlbum();
            }

            else if (mp3File.hasId3v1Tag()) {

                ID3v1 id3v1Tag = mp3File.getId3v1Tag();
                title = id3v1Tag.getTitle();
                artist = id3v1Tag.getArtist();
                albumTitle = id3v1Tag.getAlbum();

            } else {

                // if metadata is missing
                if (title == null || title.isEmpty()) {
                    title = file.getName();
                }
                if (artist == null || artist.isEmpty()) {
                    artist = "Unknown";
                }
                if (albumTitle == null) {
                    albumTitle = "";
                }

            }

            duration = (int) mp3File.getLengthInSeconds();
            Track track = new Track(title, duration, artist, albumTitle, filePath);
            return track;

        } catch (InvalidDataException | UnsupportedTagException | IOException e) {
            System.out.println("Some Error" + e);
        }
        return null;
    }

}
