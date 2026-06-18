package ucr.ac.cr.ApiGames.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucr.ac.cr.ApiGames.model.VideoGame;
import ucr.ac.cr.ApiGames.repository.VideoGameRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VideoGameService {

    @Autowired
    private VideoGameRepository repository;

    public VideoGame saveVideoGame(VideoGame game) {

        if (game.getPrice() == null || game.getPrice() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }


        Optional<VideoGame> opt = repository.findByTitle(game.getTitle());
        if (opt.isPresent()) {
            throw new IllegalStateException("Ya existe un videojuego con ese título");
        }

        return repository.save(game);
    }

}
