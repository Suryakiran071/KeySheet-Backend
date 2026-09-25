package com.keysheet.demo.repository;

import com.keysheet.demo.entity.SetlistSong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SetlistSongRepository extends JpaRepository<SetlistSong,Long> {
}
