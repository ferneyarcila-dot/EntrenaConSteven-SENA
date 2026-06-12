package com.entrenaconsteven.app.controller;

import com.entrenaconsteven.app.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @Autowired
    private VideoService videoService;

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("videos", videoService.listarVideos());

        return "inicio";
    }
}
