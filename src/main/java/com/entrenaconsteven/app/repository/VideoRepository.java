package com.entrenaconsteven.app.repository;

import com.entrenaconsteven.app.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {

}
