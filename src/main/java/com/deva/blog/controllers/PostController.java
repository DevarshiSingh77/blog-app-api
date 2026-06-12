package com.deva.blog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deva.blog.config.AppConstants;
import com.deva.blog.payloads.PostDto;
import com.deva.blog.services.PostService;

@RestController
@RequestMapping("/api")
public class PostController {
	
	@Autowired
	private PostService postService;
	
	@PostMapping("/user/{userId}/category/{categoryId}/posts")
	public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto,@PathVariable ("userId") Integer userId,@PathVariable ("categoryId") Integer categoryId){
		PostDto createPost=this.postService.createPost(postDto, userId, categoryId);
		return new ResponseEntity<>(createPost,HttpStatus.CREATED);
}
	@GetMapping("/user/{userId}/posts")
	public ResponseEntity<List<PostDto>> getPostByUser(@PathVariable ("userId") Integer userId){
		List<PostDto >fetchPost=this.postService.getPostByUser(userId);
		return new ResponseEntity<>(fetchPost,HttpStatus.OK);
	}
	@GetMapping("/category/{categoryId}/posts")
	public ResponseEntity<List<PostDto>> getPostByCategory(@PathVariable ("categoryId") Integer categoryId){
		List<PostDto >fetchPostByCategory=this.postService.getPostByCategory(categoryId);
		return new ResponseEntity<>(fetchPostByCategory,HttpStatus.OK);
	}
	@GetMapping("/posts")
	public ResponseEntity<Page<PostDto>> getAllPost(
	        @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER) Integer pageNumber,
	        @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
	        @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY) String sortBy) {
	    
	    Page<PostDto> postDtos = this.postService.getAllPost(pageNumber, pageSize, sortBy);
	    return new ResponseEntity<>(postDtos, HttpStatus.OK);
	}
	@GetMapping("/posts/{postId}")
	public ResponseEntity<PostDto> getPostById(@PathVariable ("postId") Integer postId){
		PostDto fetchPostById=this.postService.getPostById(postId);
		return new ResponseEntity<>(fetchPostById,HttpStatus.OK);
	}
	// Update Post
	@PutMapping("/posts/{postId}")
	public ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto, @PathVariable ("postId") Integer postId) {
	    PostDto updatedPost = this.postService.updatePost(postDto, postId);
	    return new ResponseEntity<>(updatedPost, HttpStatus.OK);
	}

	// Delete Post
	@DeleteMapping("/posts/{postId}")
	public ResponseEntity<String> deletePost(@PathVariable ("postId") Integer postId) {
	    this.postService.deletePost(postId);
	    return new ResponseEntity<>("Post deleted successfully", HttpStatus.OK);
	}
	@GetMapping("/posts/search/{keyword}")
	public ResponseEntity<List<PostDto>> searchPost(
	        @PathVariable(name = "keyword") String keyword) {
	    List<PostDto> postDtos = this.postService.searchPost(keyword);
	    return new ResponseEntity<>(postDtos, HttpStatus.OK);
	}
}
