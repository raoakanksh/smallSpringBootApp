package com.AK.simpleWebApp.respository;

import com.AK.simpleWebApp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
//Object type if Product and the Key type is integer...
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
