package com.coffee.fingan.service;

import com.coffee.fingan.dto.response.ProductRequest;
import com.coffee.fingan.dto.response.ProductResponse;
import com.coffee.fingan.entity.Category;
import com.coffee.fingan.entity.Product;
import com.coffee.fingan.entity.enums.ProductStatus;
import com.coffee.fingan.repository.CategoryRepository;
import com.coffee.fingan.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {
    private static final String IMAGE_FOLDER  = "products";

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final FileStorageService fileStorageService;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, FileStorageService fileStorageService) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.fileStorageService = fileStorageService;
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> listProducts(Long categoryId, ProductStatus status
                                                ,String name, Pageable pageable)
    {
        Page<Product> products = productRepository.search(categoryId, status, name, pageable);
        return products.map(ProductResponse::new);
    }

    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long Id){
        Product product = productRepository.findById(Id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"product not found"));
        return new  ProductResponse(product);
    }

    @Transactional
    public ProductResponse addProduct(ProductRequest productRequest){
        Category category = findCategory(productRequest.categoryId());

        //store image
        String image = null;
        if(productRequest.image() !=null && !productRequest.image().isBlank()){
            image = fileStorageService.uploadImage(productRequest.image(), IMAGE_FOLDER);

        }

        Product product = Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .prepTimeMinutes(productRequest.prep_time_minutes()!=null?productRequest.prep_time_minutes():3)
                .status(productRequest.status()!=null?productRequest.status():ProductStatus.UNAVAILABLE)
                .category(category)
                .image(image)
                .build();

        return new  ProductResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponse updateProduct(Long id,ProductRequest productRequest){
        Product product = productRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"product not found"));
        System.out.println(product);

        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        if(productRequest.status()!=null){
            product.setStatus(productRequest.status());
        }

        if(productRequest.prep_time_minutes()!=null){
            product.setPrepTimeMinutes(productRequest.prep_time_minutes());
        }

        product.setCategory(findCategory(productRequest.categoryId()));

        // update image
        String image = null;
        if(productRequest.image()!=null&&!productRequest.image().isBlank()){
            image = fileStorageService.uploadImage(productRequest.image(), IMAGE_FOLDER);
        }
        if(product.getImage()!=null){
            fileStorageService.delete(IMAGE_FOLDER,product.getImage());
        }
        product.setImage(image);

        return new  ProductResponse(productRepository.save(product));
    }

    public void deleteProduct(Long id){
        Product product = productRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"product not found"));

        product.setStatus(ProductStatus.UNAVAILABLE);
        productRepository.save(product);
    }


    private Category findCategory(Long id){
        return categoryRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found"));
    }


}
