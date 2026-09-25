package com.keysheet.demo;

import com.keysheet.demo.dto.SongRequest;
import com.keysheet.demo.dto.SongResponse;
import com.keysheet.demo.entity.Song;
import com.keysheet.demo.exception.SongNotFoundException;
import com.keysheet.demo.repository.SongRepository;
import com.keysheet.demo.service.SongService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SongServiceTest {

    @Mock
    private SongRepository songRepository;

    @InjectMocks
    private SongService songService;

    private Song song;
    private SongRequest songRequest;

    @BeforeEach
    void setUp() {
        song = new Song();
        song.setId(1L);
        song.setTitle("Tum Hi Ho");
        song.setArtist("Arijit Singh");
        song.setOriginalKey("A");
        song.setBpm(94);
        song.setGenre("Bollywood");
        song.setLyricsAndChords("[G]Hum tere bin [Em]ab");
        song.setNotes("Piano only in intro");

        songRequest = new SongRequest();
        songRequest.setTitle("Tum Hi Ho");
        songRequest.setArtist("Arijit Singh");
        songRequest.setOriginalKey("A");
        songRequest.setBpm(94);
        songRequest.setGenre("Bollywood");
        songRequest.setLyricsAndChords("[G]Hum tere bin [Em]ab");
        songRequest.setNotes("Piano only in intro");
    }

    @Test
    void testCreateSong() {
        when(songRepository.save(any(Song.class))).thenReturn(song);

        SongResponse response = songService.createSong(songRequest);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Tum Hi Ho", response.getTitle());
        assertEquals("Bollywood", response.getGenre());
        verify(songRepository, times(1)).save(any(Song.class));
    }

    @Test
    void testGetAllSongs() {
        when(songRepository.findAll()).thenReturn(List.of(song));

        List<SongResponse> responses = songService.getAllSongs();

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("Tum Hi Ho", responses.get(0).getTitle());
    }

    @Test
    void testGetSongByIdSuccess() {
        when(songRepository.findById(1L)).thenReturn(Optional.of(song));

        SongResponse response = songService.getSongById(1L);

        assertNotNull(response);
        assertEquals("Tum Hi Ho", response.getTitle());
    }

    @Test
    void testGetSongByIdNotFound() {
        when(songRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(SongNotFoundException.class, () -> songService.getSongById(2L));
    }

    @Test
    void testUpdateSong() {
        when(songRepository.findById(1L)).thenReturn(Optional.of(song));
        when(songRepository.save(any(Song.class))).thenReturn(song);

        SongResponse response = songService.updateSong(1L, songRequest);

        assertNotNull(response);
        assertEquals("Tum Hi Ho", response.getTitle());
        verify(songRepository, times(1)).save(song);
    }

    @Test
    void testDeleteSong() {
        when(songRepository.findById(1L)).thenReturn(Optional.of(song));
        doNothing().when(songRepository).delete(song);

        assertDoesNotThrow(() -> songService.deleteSong(1L));
        verify(songRepository, times(1)).delete(song);
    }
}
