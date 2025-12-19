package com.example.demo.repositories;

import com.example.demo.models.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalTime;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
    // Added LIMIT 1 using a native query to handle overlapping sessions
    @Query(value = "SELECT * FROM sessions WHERE :now BETWEEN start_time AND end_time LIMIT 1", nativeQuery = true)
    Optional<Session> findCurrentSession(@Param("now") LocalTime now);
}