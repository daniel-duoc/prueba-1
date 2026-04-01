package com.example.Formativacaso1.service;

import com.example.Formativacaso1.model.Product;
import com.example.Formativacaso1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getProducts() {
        return productRepository.getProducts();
    }

    public Product addProduct(Product product) {
        return productRepository.addProduct(product);
    }

    public String deleteProduct(int code) {
        productRepository.deleteProduct(code);
        return "Producto eliminado exitosamnete";
    }


}
