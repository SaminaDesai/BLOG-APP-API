package com.samina.blog.repositories;

import com.samina.blog.entities.Category;
import com.samina.blog.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepo extends JpaRepository<Post, Integer> {

    List<Post> findByUserUserId(Integer userId);

    List<Post> findByCategoryCategoryId(Integer categoryId);

    List<Post> findByCategory(Category cat);
}

