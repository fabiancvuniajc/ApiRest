package com.example.apirest.controllers;

import com.example.apirest.controllers.dto.CrearProductRequest;
import com.example.apirest.controllers.dto.ProductResponse;
import com.example.apirest.persistence.entities.Product;
import com.example.apirest.services.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    private ProductController productController;

    @BeforeEach
    void setUp() {
        productController = new ProductController(productService);
    }

    @Test
    void getProduct_debeRetornarProductos() {
        Product product = new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001");
        when(productService.findAll()).thenReturn(List.of(product));

        ResponseEntity<List<Product>> response = productController.getProduct();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(List.of(product), response.getBody());
        verify(productService).findAll();
    }

    @Test
    void getProductById_debeRetornarOkSiExiste() {
        ProductResponse product = new ProductResponse("Tecnologia", "Teclado", 20.0, 2, "T001");
        when(productService.findById(1)).thenReturn(product);

        ResponseEntity<ProductResponse> response = productController.getProductById(1);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(product, response.getBody());
    }

    @Test
    void getProductById_debeRetornarNotFoundSiNoExiste() {
        when(productService.findById(1)).thenReturn(null);

        ResponseEntity<ProductResponse> response = productController.getProductById(1);

        assertEquals(404, response.getStatusCode().value());
        assertNotNull(response);
    }

    @Test
    void createProduct_debeRetornarCreated() {
        CrearProductRequest request = new CrearProductRequest(true, "Tecnologia", "Monitor", 120.0, 5, "MO1");
        ProductResponse expected = new ProductResponse("Tecnologia", "Monitor", 120.0, 5, "MO1");
        when(productService.save(request)).thenReturn(expected);

        ResponseEntity<ProductResponse> response = productController.createProduct(request);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(expected, response.getBody());
        verify(productService).save(request);
    }

    @Test
    void updateProduct_debeRetornarCreated() {
        CrearProductRequest request = new CrearProductRequest(true, "Tecnologia", "Monitor", 120.0, 5, "MO1");
        ProductResponse expected = new ProductResponse("Tecnologia", "Monitor", 120.0, 5, "MO1");
        when(productService.update(request, 5)).thenReturn(expected);

        ResponseEntity<ProductResponse> response = productController.updateProduct(5, request);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(expected, response.getBody());
        verify(productService).update(request, 5);
    }
}
