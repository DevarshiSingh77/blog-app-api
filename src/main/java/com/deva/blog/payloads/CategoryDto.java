package com.deva.blog.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@Getter
@Setter

public class CategoryDto {
	
	private Integer id;
	
	@NotBlank(message="title can't be empty")
	@Size(min=3,max=100,message="Ttile should be under 100 characters")
	private String title;
	
	@NotEmpty(message = "Description cannot be empty")
	@Size(min=10 ,max=500,message="Description should be under 500 characters")
	private String description;

}
