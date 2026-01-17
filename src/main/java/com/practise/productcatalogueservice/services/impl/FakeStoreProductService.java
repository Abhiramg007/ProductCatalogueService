package com.practise.productcatalogueservice.services.impl;

import com.practise.productcatalogueservice.dtos.FakeStoreProductDTO;
import com.practise.productcatalogueservice.models.Product;
import com.practise.productcatalogueservice.services.IproductService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FakeStoreProductService implements IproductService {

    private RestTemplate restTemplate;

    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getProductById(Long id) {

        FakeStoreProductDTO fakeStoreProductDTO =
                restTemplate.getForObject("https://fakestoreapi.com/products/{id}",
                        FakeStoreProductDTO.class, id);

        Product product = fakeStoreProductDTO.convert();

        return product;
    }
}
