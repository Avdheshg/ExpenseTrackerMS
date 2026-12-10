package com.agt.category_service.repository;

import com.agt.category_service.entity.Category;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository {
    boolean existsByCategoryName(String name);

    List<Category> findAll();

    Optional<Category> findById(String id);

    boolean existsCategoryByName(String name);

    void insert(Category category);
}
