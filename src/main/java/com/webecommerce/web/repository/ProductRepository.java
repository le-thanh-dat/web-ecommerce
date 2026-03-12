package com.webecommerce.web.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.webecommerce.web.model.Product;

public interface ProductRepository extends JpaRepository<Product , Integer> {
	Optional<Product> findByName(String name);//kiểm tra trùng tên
}
