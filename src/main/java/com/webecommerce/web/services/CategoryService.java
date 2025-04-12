package com.webecommerce.web.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webecommerce.web.model.Category;
import com.webecommerce.web.repository.CategoryRepository;

@Service
public class CategoryService {
	    @Autowired
	    private CategoryRepository categoryRepository;
	    //thêm danh mục category
	    public Category addCategory(Category category) {
	        // Kiểm tra tên nếu cần
	        if (categoryRepository.findByName(category.getName()).isPresent()) {
	            throw new IllegalArgumentException("Tên danh mục đã tồn tại!");
	        }
	        return categoryRepository.save(category);
	    }
	    //thông báo
	    public boolean isCategoryNameExists(String name) {
	        return categoryRepository.findByName(name).isPresent();
	    }
	    
	    //đổ danh mục sản phẩm.
	    public List<Category> getAllCategories() {
	        return categoryRepository.findAll(); 
	    }
	    //xóa sản phẩm
	    public void deleteCategory(int id) {
	        categoryRepository.deleteById(id);
	    }
	    
	    //tìm kiếm 1 danh mục
	    public Category getCategoryById(int id) {
	        return categoryRepository.findById(id)
	                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy danh mục với ID = " + id));
	    }
	    
	    //cập nhật
	    public Category updateCategory(Category category) {
	        Category existing = categoryRepository.findById(category.getId())
	                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy danh mục"));

	        // Kiểm tra trùng tên nhưng loại trừ chính nó
	        Optional<Category> duplicate = categoryRepository.findByName(category.getName());

	        if (duplicate.isPresent() && duplicate.get().getId() != category.getId()) {
	            throw new IllegalArgumentException("Tên danh mục đã tồn tại!");
	        }
	        
	        existing.setName(category.getName());
	        return categoryRepository.save(existing);
	    }

}
