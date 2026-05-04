package com.samina.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samina.blog.entities.User;

public interface UserRepo extends JpaRepository<User,Integer>{

}
