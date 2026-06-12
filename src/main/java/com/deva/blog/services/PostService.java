package com.deva.blog.services;

import java.util.List;

import org.springframework.data.domain.Page;

import com.deva.blog.payloads.PostDto;

public interface PostService {
	
	
	  PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);
	PostDto updatePost(PostDto postDto,Integer postId);
	void deletePost(Integer postId);
	
	Page<PostDto> getAllPost(Integer pageNumber,Integer pafeSize,String sortBy);
	
	PostDto getPostById(Integer postId);
	List<PostDto> getPostByCategory(Integer categoryId);
	List<PostDto> getPostByUser(Integer userId);
	
	List<PostDto> searchPost(String Keyword );
	

}
