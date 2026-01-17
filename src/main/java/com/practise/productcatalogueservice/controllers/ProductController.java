package com.practise.productcatalogueservice.controllers;

import com.practise.productcatalogueservice.dtos.ProductDTO;
import com.practise.productcatalogueservice.models.Product;
import com.practise.productcatalogueservice.services.IproductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    private IproductService productService;

    public ProductController(IproductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable(name = "id") Long id) {

        Product product = productService.getProductById(id);
        ProductDTO productDTO = null;

        if(product != null){
            productDTO = product.convert();
            return new ResponseEntity<>(productDTO, HttpStatus.OK);
        }


        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/product")
    public ResponseEntity<List<ProductDTO>> getProductAllProducts() {

        List<Product> productList = productService.getAllProducts();
        List<ProductDTO> productDTOList = new ArrayList<>();

        if(productList != null && !productList.isEmpty()){
            for(Product product : productList){
                productDTOList.add(product.convert());
            }
        }

        return new ResponseEntity<>(productDTOList,HttpStatus.OK);
    }
}
