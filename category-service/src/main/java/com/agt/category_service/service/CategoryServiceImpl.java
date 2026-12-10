package com.agt.category_service.service;

import com.agt.category_service.dto.ApiResponseDto;
import com.agt.category_service.dto.CategoryRequestDto;
import com.agt.category_service.entity.Category;
import com.agt.category_service.repository.CategoryRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepository repository;

    @Override
    public ResponseEntity<ApiResponseDto<?>> getAllCategories() {
        List<Category> categories = repository.findAll();

        try {
            return ResponseEntity.ok(
                ApiResponseDto.builder()
                    .isSuccess(true)
                        .response(categories)
                        .message(categories.size() + " results found!")
                        .build()
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponseDto.builder()
                        .isSuccess(false)
                        .response("Unable to process the request")
                        .message("No results found!!")
                        .build()
            );
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> getCategoryById(String id) {
        try {
            Category category = repository.findById(id).orElse(null);

            return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .isSuccess(true)
                        .response(category)
                        .build()
            );
        }
        catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponseDto.builder()
                        .isSuccess(false)
                        .response("Unable to process right now. Try again later!")
                        .message("No results found!")
                        .build()
            );
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> createCategory(CategoryRequestDto categoryRequestDto) {
        try {
            if (repository.existsByCategoryName(categoryRequestDto.getName())) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    ApiResponseDto.builder()
                            .isSuccess(false)
                            .response("Category Name already exists!")
                            .message("Unable to create Category")
                            .build()
                );
            }

            Category category = Category.builder()
                    .categoryName(categoryRequestDto.getName())
                    .build();

            repository.insert(category);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseDto.builder()
                        .isSuccess(true)
                        .message("Category Saved successfully!")
                        .build()
            );
        }
        catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponseDto.builder()
                        .isSuccess(false)
                        .response("Unable to process right now. Try again later!")
                        .message("Unable to create Category")
                        .build()
            );
        }
    }
}
