package com.deva.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deva.blog.model.Comment;

public interface CommentRepo extends JpaRepository<Comment,Integer>{

}
