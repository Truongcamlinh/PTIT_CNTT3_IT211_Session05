package com.practive.service;

import com.practive.entity.Product;
import com.practive.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    public List<Product> getAllProducts();
    public Product getProductById(String productId);
    public Product createProduct(Product product);
    public Product updateProduct(String productId, Product request);
    public void deleteProduct(String productId);
}
