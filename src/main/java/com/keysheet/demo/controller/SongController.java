package com.keysheet.demo.controller;

import com.keysheet.demo.dto.SongRequest;
import com.keysheet.demo.dto.SongResponse;
import com.keysheet.demo.entity.Song;
import com.keysheet.demo.service.SongService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/songs")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SongResponse createSong(
            @Valid @RequestBody SongRequest request) {

        return songService.createSong(request);
    }

    @GetMapping
    public List<SongResponse> getAllSongs() {
        return songService.getAllSongs();
    }

    @GetMapping("/{id}")
    public SongResponse getSongById(@PathVariable Long id) {
        return songService.getSongById(id);
    }

    @PutMapping("/{id}")
    public SongResponse updateSong(
            @PathVariable Long id,
            @Valid @RequestBody SongRequest request) {

        return songService.updateSong(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSong(@PathVariable Long id) {
        songService.deleteSong(id);
    }

    @GetMapping("/{id}/transpose")
    public SongResponse transposeSong(@PathVariable long id,
                                      @RequestParam(required = false) Integer semitones,
                                      @RequestParam(required = false) String targetKey){

        return songService.transpose(id,targetKey,semitones);
    }

    @GetMapping("search")
    public List<SongResponse> searchSongs(@RequestParam(required = false) String query,
                                  @RequestParam(required = false) String key,
                                  @RequestParam(required = false) String genre){
        return songService.searchSongs(query,key,genre);

    }
}