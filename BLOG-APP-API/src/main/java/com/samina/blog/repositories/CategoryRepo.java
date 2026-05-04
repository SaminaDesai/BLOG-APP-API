package com.samina.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samina.blog.entities.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {
}