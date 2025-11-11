package com.AK.simpleWebApp.controller;

import com.AK.simpleWebApp.model.Product;
import com.AK.simpleWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @GetMapping("/products/{prodID}")
    //@PathVariable says the propId in the url is the same as the param...
    public Product getProdById(@PathVariable int prodID){
        return service.getProductsById(prodID);
    }

    @PostMapping("/products")
    //@requestbody basically says take the info user put in...
    public void addProduct(@RequestBody Product prod){
        service.addProduct(prod);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
        service.updateProduct(prod);

    }

    @DeleteMapping("/products/{propID}")
    public void deleteProduct(@PathVariable int propID) {
        service.deleteProduct(propID);
    }
}
