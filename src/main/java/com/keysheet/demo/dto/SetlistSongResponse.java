package com.keysheet.demo.dto;

public class SetlistSongResponse {

    private Long id;
    private Long songId;
    private String songTitle;
    private String songArtist;
    private String originalKey;
    private String performanceKey;
    private Integer performanceBpm;
    private Integer position;
    private String notes;
    private String lyricsAndChords; // Transposed to performanceKey if set

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSongId() {
        return songId;
    }

    public void setSongId(Long songId) {
        this.songId = songId;
    }

    public String getSongTitle() {
        return songTitle;
    }

    public void setSongTitle(String songTitle) {
        this.songTitle = songTitle;
    }

    public String getSongArtist() {
        return songArtist;
    }

    public void setSongArtist(String songArtist) {
        this.songArtist = songArtist;
    }

    public String getOriginalKey() {
        return originalKey;
    }

    public void setOriginalKey(String originalKey) {
        this.originalKey = originalKey;
    }

    public String getPerformanceKey() {
        return performanceKey;
    }

    public void setPerformanceKey(String performanceKey) {
        this.performanceKey = performanceKey;
    }

    public Integer getPerformanceBpm() {
        return performanceBpm;
    }

    public void setPerformanceBpm(Integer performanceBpm) {
        this.performanceBpm = performanceBpm;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getLyricsAndChords() {
        return lyricsAndChords;
    }

    public void setLyricsAndChords(String lyricsAndChords) {
        this.lyricsAndChords = lyricsAndChords;
    }
}