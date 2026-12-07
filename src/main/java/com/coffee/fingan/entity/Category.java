package com.coffee.fingan.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Category extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE ,generator = "seq_category")
    @SequenceGenerator(name ="seq_category" ,sequenceName = "seq_category",allocationSize = 1)
    private Long id;

    @Column(nullable = false,length = 100,unique = true)
    private String name;

    @Column(length = 255)
    private String description;

    @Builder.Default
    private Boolean isActive = Boolean.TRUE;

}
