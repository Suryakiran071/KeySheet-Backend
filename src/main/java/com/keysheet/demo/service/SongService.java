package com.keysheet.demo.service;

import com.keysheet.demo.dto.SongRequest;
import com.keysheet.demo.dto.SongResponse;
import com.keysheet.demo.entity.Song;
import com.keysheet.demo.exception.SongNotFoundException;
import com.keysheet.demo.repository.SongRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongService {
    private final SongRepository songRepository;
    private final MusicTheoryService musicTheoryService;

    public SongService(SongRepository songRepository, MusicTheoryService musicTheoryService) {
        this.songRepository = songRepository;
        this.musicTheoryService = musicTheoryService;
    }

    public SongResponse createSong(SongRequest request) {

        Song song = new Song();

        song.setTitle(request.getTitle());
        song.setArtist(request.getArtist());
        song.setOriginalKey(request.getOriginalKey());
        song.setKeyType(request.getKeyType() != null && !request.getKeyType().isBlank() ? request.getKeyType() : "Major");
        song.setBpm(request.getBpm());
        song.setLyricsAndChords(request.getLyricsAndChords());
        song.setNotes(request.getNotes());
        song.setGenre(request.getGenre());
        song.setDuration(request.getDuration());
        song.setTimeSignature(request.getTimeSignature());

        Song savedSong = songRepository.save(song);

        return toResponse(savedSong);
    }


    public List<SongResponse> getAllSongs() {
        return songRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SongResponse getSongById(Long id) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));
        return toResponse(song);
    }

    public SongResponse updateSong(Long id, SongRequest request) {

        Song existingSong = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));

        existingSong.setTitle(request.getTitle());
        existingSong.setArtist(request.getArtist());
        existingSong.setOriginalKey(request.getOriginalKey());
        existingSong.setKeyType(request.getKeyType() != null && !request.getKeyType().isBlank() ? request.getKeyType() : "Major");
        existingSong.setBpm(request.getBpm());
        existingSong.setLyricsAndChords(request.getLyricsAndChords());
        existingSong.setNotes(request.getNotes());
        existingSong.setGenre(request.getGenre());
        existingSong.setDuration(request.getDuration());
        existingSong.setTimeSignature(request.getTimeSignature());

        Song updatedSong = songRepository.save(existingSong);
        return toResponse(updatedSong);
    }

    public void deleteSong(Long id) {

        Song existingSong = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));

        songRepository.delete(existingSong);
    }

    private SongResponse toResponse(Song song) {

        SongResponse response = new SongResponse();

        response.setId(song.getId());
        response.setTitle(song.getTitle());
        response.setArtist(song.getArtist());
        response.setOriginalKey(song.getOriginalKey());
        response.setKeyType(song.getKeyType() != null ? song.getKeyType() : "Major");
        response.setBpm(song.getBpm());
        response.setGenre(song.getGenre());
        response.setLyricsAndChords(song.getLyricsAndChords());
        response.setNotes(song.getNotes());
        response.setDuration(song.getDuration());
        response.setTimeSignature(song.getTimeSignature());
        response.setCreatedAt(song.getCreatedAt());
        response.setUpdatedAt(song.getUpdatedAt());

        return response;
    }

    public SongResponse transpose(Long id,String targetKey, Integer semitones){
        Song song=songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));

        String transposedLyrics;
        String resultingKey=song.getOriginalKey();

        //if Target Key is provided
        if (targetKey!=null && !targetKey.isBlank()){
            transposedLyrics = musicTheoryService.transposeLyricsAndChordsToKey(
                    song.getLyricsAndChords(),
                    song.getOriginalKey(),
                    targetKey);
            resultingKey=targetKey;
        }

        //If semitones offset is given
        else if(semitones!=null && semitones!=0){
            transposedLyrics = musicTheoryService.transposeLyricsAndChords(
                    song.getLyricsAndChords(),semitones
            );
            if (song.getOriginalKey() != null && !song.getOriginalKey().isBlank()) {
                resultingKey = musicTheoryService.transposeChord(song.getOriginalKey(), semitones);
            }
        }

        else{
            transposedLyrics=song.getLyricsAndChords();
        }

        SongResponse response= toResponse(song);
        response.setLyricsAndChords(transposedLyrics);
        response.setOriginalKey(resultingKey);
        return response;
    }

    public List<SongResponse> searchSongs(String query, String key, String genre) {
        return songRepository.searchSongs(query,key,genre)
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
