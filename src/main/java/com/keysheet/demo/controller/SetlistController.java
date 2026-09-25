package com.keysheet.demo.controller;

import com.keysheet.demo.dto.SetlistRequest;
import com.keysheet.demo.dto.SetlistResponse;
import com.keysheet.demo.dto.SetlistSongRequest;
import com.keysheet.demo.entity.Setlist;
import com.keysheet.demo.service.SetlistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/setlists")
public class SetlistController {
    private final SetlistService setlistService;

    public SetlistController(SetlistService setlistService) {
        this.setlistService = setlistService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SetlistResponse createSetlist(@Valid @RequestBody SetlistRequest request){
        return setlistService.createSetlist(request);
    }

    @GetMapping
    public List<SetlistResponse> getAllSetlists(){
        return setlistService.getAllSetlists();
    }

    @PutMapping("/{id}")
    public SetlistResponse updateSetlist(@PathVariable Long id, @Valid @RequestBody SetlistRequest request) {
        return setlistService.updateSetlist(id, request);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSetlist(@PathVariable Long id) {
        setlistService.deleteSetlist(id);
    }

    @GetMapping("/{id}")
    public SetlistResponse getSetlistById(@PathVariable Long id) {
        return setlistService.getSetlistById(id);
    }

    @PostMapping("/{id}/songs")
    @ResponseStatus(HttpStatus.CREATED)
    public SetlistResponse addSongToSetlist(@PathVariable Long id,
                                            @Valid @RequestBody SetlistSongRequest request){
        return setlistService.addSongToSetlist(id,request);
    }

    @DeleteMapping("/{id}/songs/{setlistSongId}")
    public SetlistResponse removeSongFromSetlist(
            @PathVariable Long id,
            @PathVariable Long setlistSongId) {
        return setlistService.removeSongFromSetlist(id, setlistSongId);
    }

    @PutMapping("/{id}/songs/reorder")
    public SetlistResponse reorderSongs(@PathVariable Long id,
                                         @RequestBody List<Long> setlistSongIds) {
        return setlistService.reorderSongs(id, setlistSongIds);
    }
}

