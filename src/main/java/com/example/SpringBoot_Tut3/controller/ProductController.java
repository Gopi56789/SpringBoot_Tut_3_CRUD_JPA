package com.example.SpringBoot_Tut3.controller;


import com.example.SpringBoot_Tut3.model.Product;
import com.example.SpringBoot_Tut3.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @Autowired
    private ObjectMapper mapper;

    @GetMapping("/")
    public String greet(){
        return "Helloo Im from greet";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getProducts(), HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){
        Product product = service.getProductById(id);

        if (product != null){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

//    @PostMapping(value = "/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<?> addProduct(@RequestPart Product product,
//                                        @RequestPart MultipartFile imageFile){
//
//        try{
//            System.out.println(product + "*************");
////            Product product1 = service.addProduct(product, imageFile);
//            Product product1 = mapper.readValue(product, Product.class);
//
//            Product savedProduct = service.addProduct(product1, imageFile);
//            return new ResponseEntity<>(product1, HttpStatus.OK);
//        }
//        catch (Exception e){
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

@PostMapping(value = "/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ResponseEntity<?> addProduct(
        @RequestPart("product") String productData,
        @RequestPart("imageFile") MultipartFile imageFile) {

    try {
        System.out.println(productData + "^^^^^^^^^^^^^^^^");
        Product product = mapper.readValue(productData, Product.class);

        Product savedProduct = service.addProduct(product, imageFile);

        return new ResponseEntity<>(savedProduct, HttpStatus.OK);

    } catch (Exception e) {
        return new ResponseEntity<>(e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

@GetMapping("product/{productId}/image")
public ResponseEntity<byte[]> getImageById(@PathVariable int productId){
    Product product = service.getProductById(productId);

    byte[] imageFile = product.getImageData();

    return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(imageFile);
}

}
