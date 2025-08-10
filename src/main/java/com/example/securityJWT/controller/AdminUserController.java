package com.example.securityJWT.controller;

import com.example.securityJWT.dto.RequestResponse;
import com.example.securityJWT.entity.Product;
import com.example.securityJWT.repository.ProductRepository;
import com.example.securityJWT.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AdminUserController {

    private final ProductRepository productRepository;

    @GetMapping("/public/products")
    public ResponseEntity<Object> getAllProducts(){
        return ResponseEntity.ok(productRepository.findAll());
    }

    @PostMapping("/admin/saveproduct")
    public ResponseEntity<Object> saveProducts(@RequestBody RequestResponse productRequest){
        Product product = new Product();
        product.setName(productRequest.getName());
        return ResponseEntity.ok(productRepository.save(product));
    }

    @GetMapping("/user/alone")
    public ResponseEntity<Object> userAlone(){
        return ResponseEntity.ok("User alone can access this API only.");
    }

    @GetMapping("/adminuser/both")
    public ResponseEntity<Object> adminuser(){
        return ResponseEntity.ok("Both Admin and User can access this API.");
    }

}
