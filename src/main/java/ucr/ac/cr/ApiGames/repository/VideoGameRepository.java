package ucr.ac.cr.ApiGames.repository;

import org.springframework.stereotype.Repository;
import ucr.ac.cr.ApiGames.model.VideoGame;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class   VideoGameRepository {
    private final List<VideoGame> listVideoGame = new ArrayList<>();

    public VideoGame save(VideoGame game) {
        listVideoGame.add(game);
        return game;
    }

    public Optional<VideoGame> findByTitle(String title) {
        return listVideoGame.stream()
                .filter(g -> g.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

}
