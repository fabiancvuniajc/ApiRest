package com.example.apirest.controllers;

import com.example.apirest.controllers.dto.CategoryRequest;
import com.example.apirest.controllers.dto.CategoryResponse;
import com.example.apirest.services.CategoryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private CategoryController categoryController;

    @Test
    void crearCategoria_debeRetornarCategoriaCreada() {
        CategoryRequest request = new CategoryRequest("Electrónicos", "Tecnología");
        CategoryResponse expectedResponse = new CategoryResponse(1, "Electrónicos", "Tecnología");

        when(categoryService.crearCategoria("Tecnología", "Electrónicos"))
                .thenReturn(expectedResponse);

        ResponseEntity<CategoryResponse> response = categoryController.crearCategoria(request);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(expectedResponse, response.getBody());
        verify(categoryService, times(1))
                .crearCategoria("Tecnología", "Electrónicos");
    }

    @Test
    void obtenerCategorias_debeRetornarListaDeCategorias() {
        List<CategoryResponse> expectedCategories = List.of(
                new CategoryResponse(1, "Electrónicos", "Tecnología"),
                new CategoryResponse(2, "Sillas", "Muebles")
        );

        when(categoryService.obtenerCategorias()).thenReturn(expectedCategories);

        ResponseEntity<List<CategoryResponse>> response = categoryController.obtenerCategorias();

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(expectedCategories, response.getBody());
        verify(categoryService).obtenerCategorias();
    }
}
