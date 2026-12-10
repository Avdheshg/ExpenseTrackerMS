package com.agt.category_service.service;

import com.agt.category_service.dto.ApiResponseDto;
import com.agt.category_service.dto.CategoryRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

public interface CategoryService {

    ResponseEntity<ApiResponseDto<?>> getAllCategories();

    ResponseEntity<ApiResponseDto<?>> getCategoryById(String categoryId);

    ResponseEntity<ApiResponseDto<?>> createCategory(CategoryRequestDto categoryRequestDto);
}
