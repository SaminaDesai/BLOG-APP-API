package com.samina.blog.controllers;
import com.samina.blog.payloads.PostResponse;
import com.samina.blog.entities.Post;
import com.samina.blog.payloads.PostDto;
import com.samina.blog.services.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // CREATE
    @PostMapping("/user/{userId}/category/{categoryId}")
    public ResponseEntity<PostDto> createPost(
            @RequestBody PostDto postDto,
            @PathVariable Integer userId,
            @PathVariable Integer categoryId) {

        PostDto createdPost = this.postService.createPost(postDto, userId, categoryId);

        return new ResponseEntity<>(createdPost, HttpStatus.CREATED);
    }


    //get by user
    @GetMapping("/user/{userId}/posts")
    public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer userId) {
        List<PostDto> posts = this.postService.getPostsByUser(userId);
        return ResponseEntity.ok(posts);
    }

    // GET ALL


    //    Pagination

    @GetMapping("/")
    public ResponseEntity<PostResponse> getAllPosts(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(defaultValue = "PostId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        return ResponseEntity.ok(
                postService.getAllPosts(pageNumber, pageSize, sortBy, sortDir)
        );
    }


    // GET BY ID
    @GetMapping("/{postId}")
    public ResponseEntity<PostDto> getPost(@PathVariable Integer postId) {
        PostDto post = this.postService.getPostById(postId);
        return ResponseEntity.ok(post);
    }


    // DELETE
    @DeleteMapping("/{postId}")
    public ResponseEntity<String> delete(@PathVariable Integer postId) {
        this.postService.deletePost(postId);
        return ResponseEntity.ok("Deleted successfully");
    }

    @GetMapping("/category/{categoryId}/posts")
    public ResponseEntity<List<PostDto>> getPostsByCategory(@PathVariable Integer categoryId) {
        List<PostDto> posts = this.postService.getPostsByCategory(categoryId);
        return ResponseEntity.ok(posts);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<PostDto> updatePost(
            @RequestBody PostDto postDto,
            @PathVariable Integer postId) {

        PostDto updated = postService.updatePost(postDto, postId);

        return ResponseEntity.ok(updated);
    }



}