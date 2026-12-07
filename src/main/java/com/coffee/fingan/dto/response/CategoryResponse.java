package com.coffee.fingan.dto.response;

import com.coffee.fingan.entity.Category;

public record CategoryResponse(
        Long id,
        String name,
        String description,
        Boolean is_active
) {
    public CategoryResponse(Category category){
        this(category.getId(),
             category.getName(),
             category.getDescription(),
             category.getIsActive());
    }
}
