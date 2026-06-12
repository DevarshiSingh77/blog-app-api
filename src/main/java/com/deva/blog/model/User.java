package com.deva.blog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;

import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="users")
@NoArgsConstructor
@Getter
@Setter
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer id;
	
	@Column(name="user_name",nullable=false,length=25)
	
	private String name;
	private String email;
	private String password;
	private String about;
	
	@OneToMany(mappedBy="user" ,cascade=CascadeType.ALL,fetch=FetchType.LAZY)
	private List<Post> post=new ArrayList<>(); //user fetch kar le saare post mil jaynge iske
	

}
