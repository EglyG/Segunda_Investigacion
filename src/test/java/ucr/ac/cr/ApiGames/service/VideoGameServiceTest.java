package ucr.ac.cr.ApiGames.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.cr.ApiGames.model.VideoGame;
import ucr.ac.cr.ApiGames.repository.VideoGameRepository;

import java.util.Optional;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VideoGameServiceTest {

    @Mock
    private VideoGameRepository repository;


    @InjectMocks
    private VideoGameService service;

    private VideoGame newGame;

    @BeforeEach
    void setUp() {

        newGame = new VideoGame(null, "The Legend of Zelda", "Adventure", 59.99);
    }

    @Test
    void registrarVideoGameExitosamente() {

        VideoGame gameSaved = new VideoGame(1, "The Legend of Zelda", "Adventure", 59.99);


        when(repository.findByTitle("The Legend of Zelda")).thenReturn(Optional.empty());
        when(repository.save(newGame)).thenReturn(gameSaved);


        VideoGame result = service.saveVideoGame(newGame);


        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("The Legend of Zelda", result.getTitle());
        assertEquals(59.99, result.getPrice());


        verify(repository, times(1)).findByTitle("The Legend of Zelda");
        verify(repository, times(1)).save(newGame);
    }

    @Test
    void ExcepcionPrecioNegativo() {

        newGame.setPrice(-15.0);


        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.saveVideoGame(newGame);
        });

        assertEquals("El precio no puede ser negativo", exception.getMessage());


        verify(repository, never()).findByTitle(anyString());
        verify(repository, never()).save(any(VideoGame.class));
    }

}
