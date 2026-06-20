package com.deva.blog.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deva.blog.payloads.CommentDto;
import com.deva.blog.services.CommentService;

@RestController
@RequestMapping("/api")

public class CommentController {
	
	@Autowired
	public CommentService commentService;
	
	@PostMapping("/post/{postId}/comments")
	public ResponseEntity<CommentDto> createComment(@RequestBody CommentDto commentDto ,@PathVariable ("postId") Integer postId ){
		CommentDto createCommentDto=this.commentService.createComment(commentDto,postId);
		return new ResponseEntity<>(createCommentDto,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/comments/{commentId}")
	public ResponseEntity<String> deleteComment(@PathVariable ("commentId") Integer commentId){
		this.commentService.deleteComment(commentId);
		return new ResponseEntity<>("Comment Deleted",HttpStatus.OK);
	}

}
