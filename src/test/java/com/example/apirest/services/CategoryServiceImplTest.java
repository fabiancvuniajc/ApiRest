package com.example.apirest.services;

import com.example.apirest.controllers.dto.CategoryResponse;
import com.example.apirest.persistence.entities.Category;
import com.example.apirest.persistence.repositories.CategoryJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryJpaRepository categoryJpaRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    void crearCategoria_cuandoNoExiste_debeGuardarYMapearRespuesta() {
        when(categoryJpaRepository.findByNombre(anyString()))
                .thenReturn(Optional.empty());

        CategoryResponse response = categoryService.crearCategoria("Tecnologia", "Electronicos");

        ArgumentCaptor<Category> captor = ArgumentCaptor.forClass(Category.class);
        verify(categoryJpaRepository).save(captor.capture());
        verify(categoryJpaRepository, times(1)).findByNombre(anyString());
        Category saved = captor.getValue();

        assertEquals("Tecnologia", saved.getNombre());
        assertEquals("Electronicos", saved.getDescripcion());
        assertNotNull(response);
        assertEquals("Tecnologia", response.getNombre());
        assertEquals("Electronicos", response.getDescripcion());
    }

    @Test
    void crearCategoria_cuandoYaExiste_noDebeGuardarYDebeRetornarExistente() {
        Category existing = new Category(1, "Electronicos", "Tecnologia", List.of());
        when(categoryJpaRepository.findByNombre("Tecnologia")).thenReturn(Optional.of(existing));

        CategoryResponse response = categoryService.crearCategoria("Tecnologia", "Nueva descripcion");

        verify(categoryJpaRepository, never()).save(org.mockito.ArgumentMatchers.any(Category.class));
        verify(categoryJpaRepository, times(1)).findByNombre(anyString());
        assertNotNull(response);
        assertEquals(1, response.getId());
        assertEquals("Tecnologia", response.getNombre());
        assertEquals("Electronicos", response.getDescripcion());
    }

    @Test
    void obtenerCategorias_debeMapearLista() {
        Category category = new Category(1, "Electronicos", "Tecnologia", List.of());
        when(categoryJpaRepository.findAll()).thenReturn(List.of(category));

        List<CategoryResponse> response = categoryService.obtenerCategorias();

        assertEquals(1, response.size());
        assertEquals(1, response.get(0).getId());
        assertEquals("Electronicos", response.get(0).getDescripcion());
        assertEquals("Tecnologia", response.get(0).getNombre());
    }
}
