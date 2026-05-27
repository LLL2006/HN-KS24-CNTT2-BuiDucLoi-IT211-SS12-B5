package com.re.ss12b5.controller;



import com.re.ss12b5.model.ApiDataResponse;
import com.re.ss12b5.model.Product;
import com.re.ss12b5.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        value = "/api/products",
        produces = {
                MediaType.APPLICATION_JSON_VALUE,
                MediaType.APPLICATION_XML_VALUE
        }
)
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<?>> getAllProducts() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sản phẩm thành công!",
                productService.getAllProducts(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<?>> getProductById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Lấy sản phẩm theo id thành công!",
                    productService.getProductById(id),
                    HttpStatus.OK
            ), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping(consumes = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public ResponseEntity<ApiDataResponse<?>> addProduct(@RequestBody Product product) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm sản phẩm thành công!",
                productService.addProduct(product),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping(
            value = "/{id}",
            consumes = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public ResponseEntity<ApiDataResponse<?>> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product
    ) {
        try {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật sản phẩm thành công!",
                    productService.updateProduct(id, product),
                    HttpStatus.OK
            ), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }
}
