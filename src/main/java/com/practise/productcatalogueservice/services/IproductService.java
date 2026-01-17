package com.practise.productcatalogueservice.services;

import com.practise.productcatalogueservice.models.Product;

import java.util.List;

public interface IproductService {

    public Product getProductById(Long id);

    public List<Product> getAllProducts();
}
