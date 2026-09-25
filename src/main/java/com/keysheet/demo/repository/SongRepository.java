package com.keysheet.demo.repository;

import com.keysheet.demo.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song,Long> {

    @Query("SELECT s FROM Song s WHERE " +
            "(:query IS NULL OR :query = '' OR " +
            " LOWER(s.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            " LOWER(s.artist) LIKE LOWER(CONCAT('%', :query, '%'))) AND " +
            "(:genre IS NULL OR :genre = '' OR LOWER(s.genre) = LOWER(:genre)) AND " +
            "(:key IS NULL OR :key = '' OR LOWER(s.originalKey) = LOWER(:key))")
    List<Song> searchSongs(@Param("query") String query,
                           @Param("key") String key,
                            @Param("genre") String genre
            );
}

