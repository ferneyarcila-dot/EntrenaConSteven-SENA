package com.entrenaconsteven.app.controller;

import com.entrenaconsteven.app.model.Video;
import com.entrenaconsteven.app.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/videos")
@CrossOrigin(origins = "http://localhost:3000")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @GetMapping
    public List<Video> listarVideos() {
        return videoService.listarVideos();
    }

    @PostMapping
    public Video guardarVideo(@RequestBody Video video) {
        return videoService.guardarVideo(video);
    }
}