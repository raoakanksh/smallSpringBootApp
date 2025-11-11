package com.AK.simpleWebApp.service;

import com.AK.simpleWebApp.model.Product;
import com.AK.simpleWebApp.respository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductsById(int prodId) {
       return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod){
        repo.save(prod);
    }

    public void updateProduct(Product prod){
        repo.save(prod); //if the date is alr there it will update, and if its not there it will create
    }

    public void deleteProduct(int propID){
       repo.deleteById(propID);
    }

}
