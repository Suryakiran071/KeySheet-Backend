package com.keysheet.demo.dto;

import jakarta.validation.constraints.NotNull;

public class SetlistSongRequest {

    @NotNull(message = "Song ID is required")
    private Long songId;

    private Integer position;
    private String performanceKey;
    private Integer performanceBpm;
    private String notes;

    public Long getSongId() {
        return songId;
    }

    public void setSongId(Long songId) {
        this.songId = songId;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}