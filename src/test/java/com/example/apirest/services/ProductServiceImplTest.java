package com.example.apirest.services;

import com.example.apirest.controllers.dto.CrearProductRequest;
import com.example.apirest.controllers.dto.ProductResponse;
import com.example.apirest.persistence.entities.Product;
import com.example.apirest.persistence.repositories.ProductJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductJpaRepository productJpaRepository;

    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl(productJpaRepository);
    }

    @Test
    void findById_debeRetornarProductoCuandoExiste() {
        Product product = new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001");
        when(productJpaRepository.findById(1)).thenReturn(Optional.of(product));

        ProductResponse response = productService.findById(1);

        assertNotNull(response);
        assertEquals("Tecnologia", response.getCategoria());
        assertEquals("Mouse", response.getName());
    }

    @Test
    void findById_debeRetornarNullCuandoNoExiste() {
        when(productJpaRepository.findById(1)).thenReturn(Optional.empty());

        ProductResponse response = productService.findById(1);

        assertNull(response);
    }

    @Test
    void findByCategoriaAndNameAndCodigo_debeDelegarEnRepositorio() {
        List<Product> products = List.of(new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001"));
        when(productJpaRepository.findByCategoriaAndNameAndCodigo("Tecnologia", "Mouse", "M001"))
                .thenReturn(products);

        List<Product> result = productService.findByCategoriaAndNameAndCodigo("Tecnologia", "Mouse", "M001");

        assertEquals(products, result);
    }

    @Test
    void findProductsPorQuery_debeDelegarEnRepositorio() {
        List<Product> products = List.of(new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001"));
        when(productJpaRepository.findProductsPorQuery("Tecnologia", "Mouse", 1, 10)).thenReturn(products);

        List<Product> result = productService.findProductsPorQuery("Tecnologia", "Mouse", 1, 10);

        assertEquals(products, result);
    }

    @Test
    void findAll_debeDelegarEnRepositorio() {
        List<Product> products = List.of(new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001"));
        when(productJpaRepository.findAll()).thenReturn(products);

        List<Product> result = productService.findAll();

        assertEquals(products, result);
    }

    @Test
    void save_debeFallarSiNombreYaExiste() {
        CrearProductRequest request = new CrearProductRequest(true, "Tecnologia", "Mouse", 10.0, 3, "M001");
        when(productJpaRepository.findByName("Mouse"))
                .thenReturn(Optional.of(new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001")));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.save(request));

        assertEquals("Product with name Mouse already exists", ex.getMessage());
    }

    @Test
    void save_debeGuardarYRetornarRespuesta() {
        CrearProductRequest request = new CrearProductRequest(true, "Tecnologia", "Mouse", 10.0, 3, "M001");
        Product saved = new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001");
        when(productJpaRepository.findByName("Mouse")).thenReturn(Optional.empty());
        when(productJpaRepository.save(org.mockito.ArgumentMatchers.any(Product.class))).thenReturn(saved);

        ProductResponse response = productService.save(request);

        assertNotNull(response);
        assertEquals("Tecnologia", response.getCategoria());
        assertEquals("Mouse", response.getName());
    }

    @Test
    void update_debeRetornarProductoActualizadoSiExiste() {
        CrearProductRequest request = new CrearProductRequest(false, "Gaming", "Mouse Pro", 20.0, 4, "M002");
        Product existing = new Product(1, true, "Tecnologia", "Mouse", 10.0, 3, "M001");
        when(productJpaRepository.findById(1)).thenReturn(Optional.of(existing));

        ProductResponse response = productService.update(request, 1);

        assertNotNull(response);
        assertEquals("Gaming", response.getCategoria());
        assertEquals("Mouse Pro", response.getName());
        verify(productJpaRepository).save(existing);
    }

    @Test
    void update_debeRetornarNullSiNoExiste() {
        CrearProductRequest request = new CrearProductRequest(false, "Gaming", "Mouse Pro", 20.0, 4, "M002");
        when(productJpaRepository.findById(1)).thenReturn(Optional.empty());

        ProductResponse response = productService.update(request, 1);

        assertNull(response);
    }

    @Test
    void delete_debeEliminarPorId() {
        productService.delete(4);
        verify(productJpaRepository).deleteById(4);
    }
}
