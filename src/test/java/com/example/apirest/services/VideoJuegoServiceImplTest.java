package com.example.apirest.services;

import com.example.apirest.controllers.dto.VideoJuegoRequest;
import com.example.apirest.controllers.dto.VideoJuegoResponse;
import com.example.apirest.persistence.entities.Category;
import com.example.apirest.persistence.entities.VideoJuego;
import com.example.apirest.persistence.repositories.CategoryJpaRepository;
import com.example.apirest.persistence.repositories.VideoJuegoJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VideoJuegoServiceImplTest {

    @Mock
    private VideoJuegoJpaRepository videoJuegoJpaRepository;

    @Mock
    private CategoryJpaRepository categoryJpaRepository;

    private VideoJuegoServiceImpl videoJuegoService;

    @BeforeEach
    void setUp() {
        videoJuegoService = new VideoJuegoServiceImpl(videoJuegoJpaRepository, categoryJpaRepository, categoryJpaRepository);
    }

    @Test
    void crearVideoJuego_debeGuardarYRetornarRespuesta() {
        VideoJuegoRequest request = new VideoJuegoRequest("PC", "Halo", 60.0, 7, "Shooter");
        Category category = new Category(1, "Shooter", "Shooter", List.of());
        when(categoryJpaRepository.findByNombre("Shooter")).thenReturn(Optional.of(category));

        VideoJuegoResponse response = videoJuegoService.crearVideoJuego(request);

        verify(videoJuegoJpaRepository).save(ArgumentMatchers.any(VideoJuego.class));
        assertNotNull(response);
        assertEquals("Halo", response.getTitulo());
        assertEquals("PC", response.getPlataforma());
        assertEquals("Shooter", response.getCategoria());
    }

    @Test
    void crearVideoJuego_debeFallarSiCategoriaNoExiste() {
        VideoJuegoRequest request = new VideoJuegoRequest("PC", "Halo", 60.0, 7, "Shooter");
        when(categoryJpaRepository.findByNombre("Shooter")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> videoJuegoService.crearVideoJuego(request));

        assertEquals("La categoría no existe", ex.getMessage());
    }

    @Test
    void obtenerTodosLosVideoJuegos_debeMapearLista() {
        Category category = new Category(1, "Shooter", "Shooter", List.of());
        VideoJuego videoJuego = new VideoJuego(10, "PC", "Halo", 60.0, 7, category);
        when(videoJuegoJpaRepository.findAll()).thenReturn(List.of(videoJuego));

        List<VideoJuegoResponse> response = videoJuegoService.obtenerTodosLosVideoJuegos();

        assertEquals(1, response.size());
        assertEquals(10, response.get(0).getId());
        assertEquals("Halo", response.get(0).getTitulo());
        assertEquals("Shooter", response.get(0).getCategoria());
    }
}
