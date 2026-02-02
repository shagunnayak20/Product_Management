package com.example.productManagement.controller;

import com.example.productManagement.model.ProductModel;
import com.example.productManagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping("/add")
    public ProductModel addProduct(@Valid @RequestBody ProductModel product) {
        return service.addProduct(product);
    }

    // READ
    @GetMapping
    public List<ProductModel> getProducts() {
        return service.getProducts();
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable String id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    // UPDATE
//    @PutMapping("/update/{id}")
//    public ProductModel updateProduct(
//            @PathVariable String id,
//            @RequestBody ProductModel product) {
//        return service.updateProduct(id, product);
//    }
}
