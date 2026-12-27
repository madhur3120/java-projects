package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new RuntimeException("Product not found: " + id);
        }
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new RuntimeException("Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> searchByName(String name) {
        return productRepository.findAll().stream().filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
        .collect(Collectors.toList());
    }


    @Override
    public Product updateProduct(Long id, Product updatedProduct){
        Product existingProduct = productRepository.findById(id);
        if (existingProduct == null) {
            throw new RuntimeException("Product not found: " + id);
        }
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setPrice(updatedProduct.getPrice());
        return productRepository.save(existingProduct);
    }


    @Override
    public Product getDiscountedProduct(Long id, double percent) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new RuntimeException("Product not found: " + id);
        }
        double discountedPrice = product.getPrice() * (1 - percent / 100);
        return new Product(product.getId(), product.getName(), discountedPrice);
    }

    @Override
    public Product patchProduct(Long id, Product product) {
    Product existingProduct = productRepository.findById(id);
    if (existingProduct == null) {
        throw new RuntimeException("Product not found: " + id);
    }
    // Only update fields that are present in the request
    if (product.getName() != null) {
        existingProduct.setName(product.getName());
    }
    if (product.getPrice() != 0.0) { 
        existingProduct.setPrice(product.getPrice());
    }
    return productRepository.save(existingProduct);
}
}
