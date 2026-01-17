package com.practise.productcatalogueservice.models;

import com.practise.productcatalogueservice.dtos.CategoryDTO;
import com.practise.productcatalogueservice.dtos.ProductDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends  BaseClass {

    private String name;

    private String description;

    private Double price;

    private String imageUrl;

    private Category category;

    public ProductDTO convert(){

        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(this.getId());
        productDTO.setName(this.getName());
        productDTO.setDescription(this.getDescription());
        productDTO.setPrice(this.getPrice());
        productDTO.setImage(this.getImageUrl());

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setName(this.getCategory().getName());

        productDTO.setCategoryDTO(categoryDTO);

        return productDTO;
    }
}
