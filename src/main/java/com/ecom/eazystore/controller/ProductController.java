package com.ecom.eazystore.controller;

import com.ecom.eazystore.dto.ProductDto;
import com.ecom.eazystore.entity.Product;
import com.ecom.eazystore.service.impl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
public class ProductController {

    @Autowired
    ProductServiceImpl productService;

    @GetMapping
    public List<ProductDto> getProducts(){
        return productService.getAllProducts();
    }

}
