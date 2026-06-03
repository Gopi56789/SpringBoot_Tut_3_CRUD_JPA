package com.example.SpringBoot_Tut3.service;

import com.example.SpringBoot_Tut3.model.Product;
import com.example.SpringBoot_Tut3.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public List<Product> getProducts(){
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
//        product.setImageData(imageFile.getBytes());
        try {
            product.setImageData(imageFile.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return repo.save(product);
    }
}
