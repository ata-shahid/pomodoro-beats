package de.hsrm.mi.enia.mp3player.model;

import java.util.ArrayList;
import java.util.List;

public class Playlist {

    String playListName;

    List<Track> tracks;

    public Playlist(String playListName) {
        this.playListName = playListName;
        this.tracks = new ArrayList<>();
    }

    public List<Track> getTracks() {
        return new ArrayList<>(tracks);
    }

    public int numberOfTracks() {
        return tracks.size();
    }

    public Track getTrack(int index) {
        if (index < 0 || index >= tracks.size()) {
            throw new IndexOutOfBoundsException("The index must be correct");
        }

        return tracks.get(index);
    }

    public void setTracks(List<Track> tracks) {
        this.tracks = new ArrayList<>(tracks);
    }

    public void addTrack(Track track) {
        tracks.add(track);
    }

}
