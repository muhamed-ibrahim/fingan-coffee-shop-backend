package com.coffee.fingan.dto.response;

import com.coffee.fingan.FinganApplication;
import com.coffee.fingan.entity.Product;
import com.coffee.fingan.entity.enums.ProductStatus;
import com.coffee.fingan.service.FileStorageService;

import java.math.BigDecimal;

public record ProductResponse(
   Long id,
   String name,
   String description,
   BigDecimal price,
   int prep_time_minutes,
   String image,
   ProductStatus status,
   Long category_id,
   String category_name
) {
    public ProductResponse(Product p){
        this(p.getId(),p.getName(),p.getDescription(),p.getPrice()
              ,p.getPrepTimeMinutes(),FinganApplication.context.getBean(FileStorageService.class).getImagePathLocation("products",p.getImage()),p.getStatus()
              ,p.getCategory().getId(),p.getCategory().getName());
    }
}
