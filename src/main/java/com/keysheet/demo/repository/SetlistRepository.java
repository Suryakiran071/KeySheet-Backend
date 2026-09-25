package com.keysheet.demo.repository;

import com.keysheet.demo.entity.Setlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SetlistRepository extends JpaRepository<Setlist, Long> {
}
