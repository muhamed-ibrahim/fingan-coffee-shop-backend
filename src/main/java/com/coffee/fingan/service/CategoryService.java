package com.coffee.fingan.service;

import com.coffee.fingan.dto.response.CategoryRequest;
import com.coffee.fingan.dto.response.CategoryResponse;
import com.coffee.fingan.entity.Category;
import com.coffee.fingan.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Page<CategoryResponse> getAll(Boolean active,Pageable pageable) {
        Page<Category> categories =  (active!=null)?
                this.categoryRepository.findAllByIsActiveOrderByNameAsc(active,pageable)
                :this.categoryRepository.findAllByOrderByNameAsc(pageable);

        return categories.map(CategoryResponse::new);
    }

    public CategoryResponse createCategory(CategoryRequest  categoryRequest) {
        if(categoryRepository.existsByNameIgnoreCase(categoryRequest.name())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Category already exists");
        }

        Category category = Category.builder().
                name(categoryRequest.name()).
                description(categoryRequest.description()).
                isActive(categoryRequest.is_active() != null
                        ? categoryRequest.is_active()
                        : true).
                build();
        return new CategoryResponse(categoryRepository.save(category));
    }

    public CategoryResponse updateCategory(Long id,CategoryRequest  categoryRequest) {
        Category category = categoryRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found"));

        if(categoryRepository.existsByNameIgnoreCaseAndIdNot(categoryRequest.name(),category.getId())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Category already exists");
        }



        category.setName(categoryRequest.name());
        category.setDescription(categoryRequest.description());
        category.setIsActive(categoryRequest.is_active() != null
                ? categoryRequest.is_active()
                : category.getIsActive());

        return new CategoryResponse(categoryRepository.save(category));
    }

    public void deleteCategory(Long id){

        Category category = categoryRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found"));

        categoryRepository.delete(category);
    }


}
