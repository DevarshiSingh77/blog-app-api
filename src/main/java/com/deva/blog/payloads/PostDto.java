package com.deva.blog.payloads;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.deva.blog.model.Comment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostDto {

	private Integer postId;
	private String title;
	
	private String content;
	
	private String imageName;
	
	private Date addDate;
	
	
	private CategoryDto category;
	private UserDto user;
	
	private Set<CommentDto> comments=new HashSet<>();
	
//	The field names in Post.java and PostDto.java must be the same — the types can be different (Category vs CategoryDto), ModelMapper handles that automatically.
	
	
}
