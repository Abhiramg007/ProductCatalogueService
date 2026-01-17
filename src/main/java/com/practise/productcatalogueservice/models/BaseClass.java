package com.practise.productcatalogueservice.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
public class BaseClass {

    private Long id;

    private Date createdAt;

    private Date updatedAt;
}
