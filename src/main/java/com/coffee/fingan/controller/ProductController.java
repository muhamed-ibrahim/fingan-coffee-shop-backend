package com.coffee.fingan.controller;

import com.coffee.fingan.dto.response.ProductRequest;
import com.coffee.fingan.entity.enums.ProductStatus;
import com.coffee.fingan.service.ProductService;
import com.coffee.fingan.shared.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Object> listOfProducts(@RequestParam(name = "categoryId",required = false) Long categoryId,
                                                 @RequestParam(name = "status",required = false)ProductStatus status,
                                                 @RequestParam(name = "name",required = false) String name, Pageable pageable){
        if(name == null){
            name = "";
        }
        return ApiResponse.success("products retrivied successfully.",
                                    productService.listProducts(categoryId,status,name,pageable), HttpStatus.OK);

    }

    @GetMapping("{id}")
    public ResponseEntity<Object> getProduct(@PathVariable(name = "id") Long id){
        return ApiResponse.success("product retrivied successfully.",
                productService.getProduct(id), HttpStatus.OK);

    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Object> addProduct(@Valid @RequestBody ProductRequest productRequest){
        return ApiResponse.success("product created successfully.",productService.addProduct(productRequest), HttpStatus.CREATED);

    }

    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Object> updateProduct(@PathVariable(name = "id") Long id, @RequestBody ProductRequest productRequest){
        return ApiResponse.success("product updated successfully.",productService.updateProduct(id,productRequest), HttpStatus.OK);

    }


    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Object> deleteProduct(@PathVariable(name = "id") Long id){
        productService.deleteProduct(id);
        return ApiResponse.success("product deleted successfully.",null, HttpStatus.OK);
    }
}
