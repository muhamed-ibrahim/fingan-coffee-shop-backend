package com.coffee.fingan.repository;

import com.coffee.fingan.entity.Product;
import com.coffee.fingan.entity.enums.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    @EntityGraph(attributePaths = "category")
    @Query("""
            SELECT p FROM Product p WHERE (:categoryId is null or p.category.id = :categoryId)
            and (:status is null or p.status = :status)
            and (:name is null or lower(p.name) like lower(concat('%',:name,'%') ) )
            """)
    Page<Product> search(@Param("categoryId")  Long categoryId
            ,@Param("status") ProductStatus status
            ,@Param("name") String name, Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Optional<Product> findById(Long id);

}
