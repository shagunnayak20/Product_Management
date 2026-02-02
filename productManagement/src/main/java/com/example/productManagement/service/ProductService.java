package com.example.productManagement.service;

import com.example.productManagement.model.ProductModel;
import com.example.productManagement.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // CREATE

    public ProductModel addProduct(ProductModel product) {
        return repository.save(product);
    }

    // READ
    public List<ProductModel> getProducts() {
        return repository.findAll();
    }

    // UPDATE
//    public ProductModel updateProduct(String id, ProductModel product) {
//        ProductModel existingProduct = repository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        existingProduct.setName(product.getName());
//        existingProduct.setPrice(product.getPrice());
//        existingProduct.setStock(product.getStock());
//
//        return repository.save(existingProduct);
//    }

    // DELETE
    public void deleteProduct(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        repository.deleteById(id);
    }
}
