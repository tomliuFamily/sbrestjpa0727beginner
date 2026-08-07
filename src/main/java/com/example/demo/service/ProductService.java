package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service  // (1) 標記為 Spring 元件
public class ProductService {

    private final ProductRepository productRepository;

    // (2) 建構子注入：比 @Autowired 更推薦，便於單元測試
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();  // (3)
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);  // (4)
    }

    public Product create(Product product) {
        return productRepository.save(product);  // (5) id 為 null → INSERT
    }

    public Optional<Product> update(Long id, Product updated) {
        return productRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setPrice(updated.getPrice());
            existing.setStock(updated.getStock());
            existing.setCategory(updated.getCategory());
            return productRepository.save(existing);  // (6) id 有值 → UPDATE
        });
    }

    public boolean delete(Long id) {
        if (productRepository.existsById(id)) {  // (7) 確認是否存在
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}