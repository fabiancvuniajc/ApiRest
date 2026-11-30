package com.example.apirest.controllers;

import com.example.apirest.controllers.dto.CategoryRequest;
import com.example.apirest.controllers.dto.CategoryResponse;
import com.example.apirest.services.CategoryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private CategoryController categoryController;

    @Test
    void crearCategoria_devuelveCategoriaCreada() {
        CategoryRequest request = new CategoryRequest("Descripcion", "Nombre");
        CategoryResponse expected = new CategoryResponse(1, "Descripcion", "Nombre");
        when(categoryService.crearCategoria("Nombre", "Descripcion")).thenReturn(expected);

        ResponseEntity<CategoryResponse> response = categoryController.crearCategoria(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
        verify(categoryService).crearCategoria("Nombre", "Descripcion");
    }

    @Test
    void obtenerCategorias_devuelveListaDeCategorias() {
        List<CategoryResponse> expected = List.of(
                new CategoryResponse(1, "Desc1", "Nombre1"),
                new CategoryResponse(2, "Desc2", "Nombre2"));
        when(categoryService.obtenerCategorias()).thenReturn(expected);

        ResponseEntity<?> response = categoryController.obtenerCategorias();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
        verify(categoryService).obtenerCategorias();
    }

    @Test
    void obtenerCategorias_devuelveListaVaciaCuandoNoHayCategorias() {
        when(categoryService.obtenerCategorias()).thenReturn(Collections.emptyList());

        ResponseEntity<?> response = categoryController.obtenerCategorias();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(((List<?>) response.getBody()).isEmpty());
    }
}
