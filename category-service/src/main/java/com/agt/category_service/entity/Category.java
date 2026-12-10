package com.agt.category_service.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Category {

//    @Id
    private String id;

    private String categoryName;
}
