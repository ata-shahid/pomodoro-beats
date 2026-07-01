package de.hsrm.mi.enia.mp3player.model;

public class Track {

    private String title;
    private int duration;
    private String artist;
    private String albumTitle;
    private String filePath;

    public Track(String title, int duration, String artist, String albumTitle, String filePath) {
        this.title = title;
        this.duration = duration;
        this.artist = artist;
        this.albumTitle = albumTitle;
        this.filePath = filePath;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbumTitle() {
        return albumTitle;
    }

    public String getFilePath() {
        return filePath;
    }

}
