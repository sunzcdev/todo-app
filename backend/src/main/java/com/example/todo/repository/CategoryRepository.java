package com.example.todo.repository;

import com.example.todo.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);

    @Modifying
    @Query("UPDATE Todo t SET t.category = null WHERE t.category.id = :categoryId")
    void clearCategoryFromTodos(@Param("categoryId") Long categoryId);
}
