package com.webecommerce.web.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.webecommerce.web.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	//kiểm tra mail có trung không
	 Optional<User> findByEmail(String email);
}
