package com.example.Formativacaso1.repository;

import com.example.Formativacaso1.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class ProductRepository {

    private  List<Product> products = new ArrayList<>();

    public List<Product> getProducts() {
        return products;
    }

    public Product getProduct(String name){
        for(Product product:products){
            if(product.getName().equals(name)){
                return product;
            }
        }return null;
    }

    public Product addProduct(Product product){
        products.add(product);
        return product;
    }

    public Product deleteProduct(int code){
        for(Product product:products){
            if(product.getCode()==code){
                products.remove(product);
                return product;
            }
        }return null;
    }


    public ProductRepository() {
        products.add(new Product(1,"Final Fantasy", 10));
        products.add(new Product(2,"Nier Automata", 11));
        products.add(new Product(3,"Persona", 12));
        products.add(new Product(4,"Fire Emblem", 13));
        products.add(new Product(5,"Zenless Zone Zero", 14));
        products.add(new Product(6,"Wuthering Waves", 15));
    }





}
