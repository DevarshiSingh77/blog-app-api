package com.deva.blog.services;

import java.util.List;

import com.deva.blog.payloads.CategoryDto;

public interface CategoryService {
	
	CategoryDto createCategory(CategoryDto categoryDto);
	CategoryDto updateCategory(CategoryDto categoryDto,Integer id);
	void  deleteCategory(Integer id);
	CategoryDto getCategoryById(Integer id);
	List<CategoryDto> getAllCategory();
	
	

}
