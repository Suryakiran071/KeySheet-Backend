package com.keysheet.demo.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class SetlistRequest {

    @NotBlank(message = "Setlist name is required")
    private String name;
    private LocalDate eventDate;
    private String venue;
    private String description;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getEventDate() {
        return eventDate;
    }
    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }
    public String getVenue() {
        return venue;
    }
    public void setVenue(String venue) {
        this.venue = venue;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
