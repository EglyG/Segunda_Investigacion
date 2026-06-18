package ucr.ac.cr.ApiGames.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.JstlUtils;
import ucr.ac.cr.ApiGames.model.VideoGame;
import ucr.ac.cr.ApiGames.service.VideoGameService;

import java.util.List;

@RestController
@RequestMapping("/api/videogames")
public class VideoGameController {

    @Autowired
    private VideoGameService service;

    @PostMapping
    public ResponseEntity<VideoGame> save(@RequestBody VideoGame videoGame) {
        VideoGame created = service.saveVideoGame(videoGame);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

}
