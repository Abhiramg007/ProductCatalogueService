package com.practise.productcatalogueservice.services.impl;

import com.practise.productcatalogueservice.dtos.FakeStoreProductDTO;
import com.practise.productcatalogueservice.models.Product;
import com.practise.productcatalogueservice.services.IproductService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class FakeStoreProductService implements IproductService {

    private RestTemplate restTemplate;

    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getProductById(Long id) {

        /*

        it will only return object without any headers

        FakeStoreProductDTO fakeStoreProductDTO =
                restTemplate.getForObject("https://fakestoreapi.com/products/{id}",
                        FakeStoreProductDTO.class, id);
        */

        ResponseEntity<FakeStoreProductDTO> response = restTemplate.getForEntity(
                "https://fakestoreapi.com/products/{id}", FakeStoreProductDTO.class,id);

        if(response.hasBody()){
            return response.getBody().convert();
        }


        return null;
    }

    @Override
    public List<Product> getAllProducts() {

        ResponseEntity<FakeStoreProductDTO[]> fakestoreProductList =
                restTemplate.getForEntity("https://fakestoreapi.com/products",FakeStoreProductDTO[].class);

        List<Product> productList = new ArrayList<>();

        if(fakestoreProductList.hasBody()){
            for(FakeStoreProductDTO fakeStoreProductDTO : fakestoreProductList.getBody()){
                productList.add(fakeStoreProductDTO.convert());
            }
        }

        return productList;
    }
}
