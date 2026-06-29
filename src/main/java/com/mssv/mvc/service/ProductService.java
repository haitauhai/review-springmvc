package com.mssv.mvc.service;

import com.mssv.mvc.entity.Product;
import com.mssv.mvc.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public List<Product> getProducts() {
        return productRepository.findAll();
    }
    public Product getProduct(int id) {
        return productRepository.findById(id).get();
    }
    public String addProduct(Product product) {
        if(product.getPrice()<0){
            throw new IllegalArgumentException("Price cannot be negative");
        }
        productRepository.save(product);
        return "Product added";
    }
    public String updateProduct(Product product) {
        Product oldProduct = productRepository.findById(product.getId()).get();
        if(oldProduct == null){
            throw new IllegalArgumentException("Product does not exist");
        }
        oldProduct.setDescription(product.getDescription());
        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setType(product.getType());
        productRepository.save(oldProduct);
        return "Product updated";
    }
    public String deleteProduct(int id) {
        Product product = productRepository.findById(id).get();
        if(product == null){
            throw new IllegalArgumentException("Product does not exist");
        }
        productRepository.delete(product);
        return "Product deleted";
    }
}
