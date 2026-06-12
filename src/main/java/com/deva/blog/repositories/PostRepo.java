package com.deva.blog.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deva.blog.model.Category;
import com.deva.blog.model.Post;
import com.deva.blog.model.User;

public interface PostRepo extends JpaRepository<Post,Integer> {

		List<Post> findByUser(User user);
		List<Post> findByCategory(Category category);
		   List<Post> findByTitleContaining(String keyword);
		
}

//Why it was empty for User and Category APIs:
//When you were building User/Category APIs, you only needed basic CRUD — save(), findById(), findAll(), delete() — which JpaRepository already provides out of the box. So no extra methods were needed.
//But for Post, you need custom queries like:
//
//"Give me all posts by a specific user"
//"Give me all posts under a specific category"
//
//JpaRepository doesn't have those built-in, so you declare them here and Spring Data JPA auto-implements them at runtime by reading the method name — no SQL needed.