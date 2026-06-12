package com.deva.blog.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deva.blog.exception.ResourceNotFoundException;
import com.deva.blog.model.Category;
import com.deva.blog.payloads.CategoryDto;
import com.deva.blog.repositories.CategoryRepo;
import com.deva.blog.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private CategoryRepo categoryRepo;
	
	

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		// TODO Auto-generated method stub
		Category category=this.dtoToCategory(categoryDto);
		Category savedCategory=this.categoryRepo.save(category);
		return this.categoryToDto(savedCategory);
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer id) {
		// TODO Auto-generated method stub
		Category category=this.categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category","Id",id));
		category.setTitle(categoryDto.getTitle());
		category.setDescription(categoryDto.getDescription());
		Category categoryUpdate=this.categoryRepo.save(category);
		CategoryDto categoryDto1=this.categoryToDto(categoryUpdate);
		return categoryDto1 ;
	}

	@Override
	public void deleteCategory(Integer id) {
		// TODO Auto-generated method stub
		Category category=this.categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category","Id",id));
		this.categoryRepo.delete(category);

	}

	@Override
	public CategoryDto getCategoryById(Integer id) {
		// TODO Auto-generated method stub
		Category category=this.categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category","Id",id));
		
		return this.categoryToDto(category);
	}

	@Override
	public List<CategoryDto> getAllCategory() {
		// TODO Auto-generated method stub
		List<Category> categories=this.categoryRepo.findAll();
		List<CategoryDto> categoryDto = categories.stream()
			    .map(category -> this.categoryToDto(category))
			    .collect(Collectors.toList());
		
		return categoryDto;
	}
	
	private Category dtoToCategory(CategoryDto categoryDto) {
		Category category=this.modelMapper.map(categoryDto,Category.class);
		return category;
	}
	private CategoryDto categoryToDto(Category category) {
		CategoryDto categoryDto=this.modelMapper.map(category,CategoryDto.class );
		return categoryDto;
	}
	
	

}
