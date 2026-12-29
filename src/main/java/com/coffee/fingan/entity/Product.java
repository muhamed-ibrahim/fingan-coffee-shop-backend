package com.coffee.fingan.entity;

import com.coffee.fingan.entity.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_product")
    @SequenceGenerator(name = "seq_product",sequenceName = "seq_product",allocationSize = 1)
    private Long id;

    @Column(length = 150,nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(precision = 10,scale = 2,nullable = false)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    @Builder.Default
    @Column(name = "prep_time_minutes", nullable = false)
    private int prepTimeMinutes = 3;

    private String image;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "category_id",nullable = false)
    private Category category;

}
