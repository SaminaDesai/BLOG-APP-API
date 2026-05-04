package com.samina.blog.services;

import com.samina.blog.entities.Post;
import com.samina.blog.payloads.PostDto;
import com.samina.blog.payloads.PostResponse;


import java.util.List;

public interface PostService {

    PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);

    PostDto updatePost(PostDto PostDto, Integer postId);

    void deletePost(Integer postId);

    PostDto getPostById(Integer postId);

//    List<PostDto> getAllPosts();

    List<PostDto> getPostsByUser(Integer userId);

    List<PostDto> getPostsByCategory(Integer categoryId);

    List<PostDto> searchPosts(String keyword);

    PostResponse getAllPosts(int pageNumber, int pageSize,
                             String sortBy, String sortDir);
}