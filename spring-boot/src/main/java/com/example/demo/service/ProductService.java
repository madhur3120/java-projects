package com.example.demo.service;

import com.example.demo.model.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(Product product);

    Product getProductById(Long id);

    List<Product> getAllProducts();

    void deleteProduct(Long id);

    List<Product> searchByName(String name);

    Product updateProduct(Long id, Product product);

    Product getDiscountedProduct(Long id, double percent);

    Product patchProduct(Long id, Product product);

}
