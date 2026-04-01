package com.example.Formativacaso1.controller;

import com.example.Formativacaso1.model.Product;
import com.example.Formativacaso1.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getProducts(){
        return productService.getProducts();
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @DeleteMapping("/{code}")
    public String deleteProduct(@PathVariable int code){
        return productService.deleteProduct(code);
    }


}
