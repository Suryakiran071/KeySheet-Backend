package com.keysheet.demo.service;

import com.keysheet.demo.dto.SetlistRequest;
import com.keysheet.demo.dto.SetlistResponse;
import com.keysheet.demo.dto.SetlistSongRequest;
import com.keysheet.demo.dto.SetlistSongResponse;
import com.keysheet.demo.entity.Setlist;
import com.keysheet.demo.entity.SetlistSong;
import com.keysheet.demo.entity.Song;
import com.keysheet.demo.exception.SetlistNotFoundException;
import com.keysheet.demo.exception.SongNotFoundException;
import com.keysheet.demo.repository.SetlistRepository;
import com.keysheet.demo.repository.SetlistSongRepository;
import com.keysheet.demo.repository.SongRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SetlistService {

    private final SetlistRepository setlistRepository;
    private final SetlistSongRepository setlistSongRepository;
    private final MusicTheoryService musicTheoryService;
    private final SongRepository songRepository;

    public SetlistService(SetlistRepository setlistRepository,
                          SetlistSongRepository setlistSongRepository,
                          MusicTheoryService musicTheoryService,
                          SongRepository songRepository) {
        this.setlistRepository = setlistRepository;
        this.setlistSongRepository = setlistSongRepository;
        this.musicTheoryService = musicTheoryService;
        this.songRepository = songRepository;
    }

    public SetlistResponse createSetlist(SetlistRequest request){
        Setlist setlist=new Setlist();
        setlist.setName(request.getName());
        setlist.setEventDate(request.getEventDate());
        setlist.setVenue(request.getVenue());
        setlist.setDescription(request.getDescription());

        setlistRepository.save(setlist);
        return toResponse(setlist);
    }

    public List<SetlistResponse> getAllSetlists(){
        return setlistRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SetlistResponse getSetlistById(Long id) {
        Setlist setlist = setlistRepository.findById(id)
                .orElseThrow(() -> new SetlistNotFoundException(id));
        return toResponse(setlist);
    }

    public SetlistResponse updateSetlist(Long id, SetlistRequest request) {
        Setlist existing = setlistRepository.findById(id)
                .orElseThrow(() -> new SetlistNotFoundException(id));
        existing.setName(request.getName());
        existing.setEventDate(request.getEventDate());
        existing.setVenue(request.getVenue());
        existing.setDescription(request.getDescription());
        Setlist updated = setlistRepository.save(existing);
        return toResponse(updated);
    }

    public void deleteSetlist(Long id) {
        Setlist existing = setlistRepository.findById(id)
                .orElseThrow(() -> new SetlistNotFoundException(id));
        setlistRepository.delete(existing);
    }

    @Transactional
    public SetlistResponse addSongToSetlist(Long setlistId, SetlistSongRequest request){
        Setlist setlist=setlistRepository.findById(setlistId)
                .orElseThrow(()->new SetlistNotFoundException(setlistId));

        Song song=songRepository.findById(request.getSongId())
                .orElseThrow(()->new SongNotFoundException(request.getSongId()));

        SetlistSong setlistSong = new SetlistSong();
        setlistSong.setSetlist(setlist);
        setlistSong.setSong(song);

        //Add to end if no position specified
        int nextPosition = (request.getPosition()!=null)
                ? request.getPosition()
                : setlist.getSetlistSongs().size()+1;

        setlistSong.setPosition(nextPosition);

        // Default performanceKey to originalKey if not provided
        String perfKey = (request.getPerformanceKey() != null && !request.getPerformanceKey().isBlank())
                ? request.getPerformanceKey()
                : song.getOriginalKey();
        setlistSong.setPerformanceKey(perfKey);

        // Default performanceBpm to song bpm if not provided
        Integer perfBpm = (request.getPerformanceBpm() != null)
                ? request.getPerformanceBpm()
                : song.getBpm();
        setlistSong.setPerformanceBpm(perfBpm);

        setlistSong.setNotes(request.getNotes());

        setlist.getSetlistSongs().add(setlistSong);
        Setlist updated = setlistRepository.save(setlist);
        return toResponse(updated);
    }

    @Transactional
    public SetlistResponse removeSongFromSetlist(Long setlistId, Long setlistSongId) {
        Setlist setlist = setlistRepository.findById(setlistId)
                .orElseThrow(() -> new SetlistNotFoundException(setlistId));
        setlist.getSetlistSongs().removeIf(ss -> ss.getId().equals(setlistSongId));
        // Re-index remaining songs (1, 2, 3...)
        for (int i = 0; i < setlist.getSetlistSongs().size(); i++) {
            setlist.getSetlistSongs().get(i).setPosition(i + 1);
        }
        Setlist updated = setlistRepository.save(setlist);
        return toResponse(updated);
    }

    @Transactional
    public SetlistResponse reorderSongs(Long setlistId, List<Long> setlistSongIds) {
        Setlist setlist = setlistRepository.findById(setlistId)
                .orElseThrow(() -> new SetlistNotFoundException(setlistId));

        List<SetlistSong> songs = setlist.getSetlistSongs();
        for (int i = 0; i < setlistSongIds.size(); i++) {
            Long targetId = setlistSongIds.get(i);
            for (SetlistSong ss : songs) {
                if (ss.getId().equals(targetId)) {
                    ss.setPosition(i + 1);
                    break;
                }
            }
        }
        // Sort by new position
        songs.sort((a, b) -> Integer.compare(a.getPosition(), b.getPosition()));
        Setlist updated = setlistRepository.save(setlist);
        return toResponse(updated);
    }

    private SetlistResponse toResponse(Setlist setlist) {
        SetlistResponse response=new SetlistResponse();
        response.setId(setlist.getId());
        response.setName(setlist.getName());
        response.setEventDate(setlist.getEventDate());
        response.setVenue(setlist.getVenue());
        response.setDescription(setlist.getDescription());
        response.setCreatedAt(setlist.getCreatedAt());
        response.setUpdatedAt(setlist.getUpdatedAt());

        List<SetlistSongResponse> songResponses = new ArrayList<>();
        if (setlist.getSetlistSongs()!=null){
            for (SetlistSong ss:setlist.getSetlistSongs()){
                SetlistSongResponse ssr=new SetlistSongResponse();
                ssr.setId(ss.getId());
                ssr.setPosition(ss.getPosition());
                ssr.setPerformanceKey(ss.getPerformanceKey());
                ssr.setPerformanceBpm(ss.getPerformanceBpm());
                ssr.setNotes(ss.getNotes());

                if (ss.getSong()!=null){
                    Song s=ss.getSong();
                    ssr.setSongId(s.getId());
                    ssr.setSongTitle(s.getTitle());
                    ssr.setSongArtist(s.getArtist());
                    ssr.setOriginalKey(s.getOriginalKey());

                    String lyricsAndChords = s.getLyricsAndChords();
                    if (ss.getPerformanceKey() != null && !ss.getPerformanceKey().isBlank()
                            && s.getOriginalKey() != null && !s.getOriginalKey().isBlank()) {
                        lyricsAndChords = musicTheoryService.transposeLyricsAndChordsToKey(
                                lyricsAndChords,
                                s.getOriginalKey(),
                                ss.getPerformanceKey()
                        );
                    }
                    ssr.setLyricsAndChords(lyricsAndChords);
                }
                songResponses.add(ssr);
            }
        }
        response.setSongs(songResponses);
        return response;
    }

}
