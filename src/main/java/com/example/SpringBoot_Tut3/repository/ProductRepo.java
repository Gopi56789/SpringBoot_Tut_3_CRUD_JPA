package com.example.SpringBoot_Tut3.repository;

import com.example.SpringBoot_Tut3.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
