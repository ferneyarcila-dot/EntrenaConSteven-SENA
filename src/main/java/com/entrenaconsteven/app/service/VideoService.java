package com.entrenaconsteven.app.service;

import com.entrenaconsteven.app.model.Video;
import com.entrenaconsteven.app.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    public List<Video> listarVideos() {
        return videoRepository.findAll();
    }

    public Video guardarVideo(Video video) {
        return videoRepository.save(video);
    }
}