package com.example.apirest.controllers;

import com.example.apirest.controllers.dto.VideoJuegoRequest;
import com.example.apirest.controllers.dto.VideoJuegoResponse;
import com.example.apirest.services.VideoJuegoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VideoJuegoControllerTest {

    @Mock
    private VideoJuegoService videoJuegoService;

    private VideoJuegoController videoJuegoController;

    @BeforeEach
    void setUp() {
        videoJuegoController = new VideoJuegoController(videoJuegoService);
    }

    @Test
    void crearVideoJuego_debeRetornarVideoJuegoCreado() {
        VideoJuegoRequest request = new VideoJuegoRequest("PC", "Halo", 60.0, 7, "Shooter");
        VideoJuegoResponse expected = new VideoJuegoResponse(1, "PC", "Halo", 60.0, 7, "Shooter");
        when(videoJuegoService.crearVideoJuego(request)).thenReturn(expected);

        ResponseEntity<VideoJuegoResponse> response = videoJuegoController.crearVideoJuego(request);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(expected, response.getBody());
        verify(videoJuegoService).crearVideoJuego(request);
    }

    @Test
    void obtenerTodosLosVideoJuegos_debeRetornarLista() {
        List<VideoJuegoResponse> expected = List.of(
                new VideoJuegoResponse(1, "PC", "Halo", 60.0, 7, "Shooter")
        );
        when(videoJuegoService.obtenerTodosLosVideoJuegos()).thenReturn(expected);

        ResponseEntity<?> response = videoJuegoController.obtenerTodosLosVideoJuegos();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(expected, response.getBody());
        verify(videoJuegoService).obtenerTodosLosVideoJuegos();
    }
}
