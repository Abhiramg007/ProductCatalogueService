package com.practise.productcatalogueservice.controllers;

import com.practise.productcatalogueservice.dtos.ProductDTO;
import com.practise.productcatalogueservice.models.Product;
import com.practise.productcatalogueservice.services.IproductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private IproductService productService;

    public ProductController(IproductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public ProductDTO getProductById(@PathVariable(name = "id") Long id) {

        Product product = productService.getProductById(id);

        ProductDTO productDTO = product.convert();

        return productDTO;
    }
}
