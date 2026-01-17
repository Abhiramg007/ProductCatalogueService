package com.practise.productcatalogueservice.dtos;

import com.practise.productcatalogueservice.models.Category;
import com.practise.productcatalogueservice.models.Product;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FakeStoreProductDTO {

    private Long id;

    private String title;

    private Double price;

    private String description;

    private String category;

    private String image;

    public Product convert(){

        Product product = new Product();
        product.setId(this.getId());
        product.setName(this.getTitle());
        product.setPrice(this.getPrice());
        product.setDescription(this.getDescription());
        product.setImageUrl(this.getImage());

        Category category = new Category();
        category.setName(this.getCategory());

        product.setCategory(category);

        return product;
    }
}
