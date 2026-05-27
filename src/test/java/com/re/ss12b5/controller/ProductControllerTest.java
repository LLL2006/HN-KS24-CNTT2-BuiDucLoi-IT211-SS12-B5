package com.re.ss12b5.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.re.ss12b5.model.Product;
import com.re.ss12b5.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAll_ReturnHttp200AndJsonArray() throws Exception {
        List<Product> products = List.of(
                new Product(1L, "Laptop", 15000000.0, 5)
        );

        Mockito.when(productService.getAllProducts()).thenReturn(products);

        mockMvc.perform(get("/api/products")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data", hasSize(1)));
    }

    @Test
    void getById_NotFound_Return404() throws Exception {
        Mockito.when(productService.getProductById(999L))
                .thenThrow(new RuntimeException("Không tìm thấy sản phẩm có id = 999"));

        mockMvc.perform(get("/api/products/999")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void post_Return201AndBodyContainsId() throws Exception {
        Product request = new Product(null, "Mouse", 200000.0, 10);
        Product response = new Product(2L, "Mouse", 200000.0, 10);

        Mockito.when(productService.addProduct(any(Product.class))).thenReturn(response);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").value(2));
    }

    @Test
    void delete_Return204NoContent() throws Exception {
        Mockito.doNothing().when(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/products/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void getById_Found_Return200() throws Exception {
        Product product = new Product(
                1L,
                "Laptop",
                15000000.0,
                5
        );

        Mockito.when(productService.getProductById(1L))
                .thenReturn(product);

        mockMvc.perform(get("/api/products/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.name").value("Laptop"));
    }

    @Test
    void delete_NotFound_Return404() throws Exception {
        Mockito.doThrow(
                new RuntimeException("Không tìm thấy sản phẩm có id = 999")
        ).when(productService).deleteProduct(999L);

        mockMvc.perform(delete("/api/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void update_Return200() throws Exception {
        Product request = new Product(
                null,
                "Mouse",
                200000.0,
                10
        );

        Product response = new Product(
                1L,
                "Mouse",
                200000.0,
                10
        );

        Mockito.when(productService.updateProduct(
                Mockito.eq(1L),
                any(Product.class)
        )).thenReturn(response);

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1));
    }
}
