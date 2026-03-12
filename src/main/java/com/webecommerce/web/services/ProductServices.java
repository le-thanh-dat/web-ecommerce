package com.webecommerce.web.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webecommerce.web.model.Category;
import com.webecommerce.web.model.Product;
import com.webecommerce.web.repository.ProductRepository;

@Service
public class ProductServices {
	@Autowired
	private ProductRepository productRepository ;
	//đổ dang sách sản phẩm
	public List<Product> getAllproduct() {
		return productRepository.findAll();
	}
	//tìm 1 sản phẩm
	public Product getProductById(int id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
	}
	//thêm 1 sản phẩm
	public Product createProduct(Product product) {
		// Kiểm tra trùng tên nhưng loại trừ chính nó
		Optional<Product> duplicate = productRepository.findByName(product.getName());
		if (duplicate.isPresent() && duplicate.get().getId() != product.getId()) {
			throw new IllegalArgumentException("Tên sản phẩm đã tồn tại!");
		}
		return productRepository.save(product);
	}
	
	//cập nhật 1 sản phẩm
	public Product updateProduct(int id, Product updatedProduct) {
	    // Lấy sản phẩm hiện tại từ cơ sở dữ liệu
	    Product existingProduct = getProductById(id);

	    // Kiểm tra tên sản phẩm đã tồn tại hay chưa
	    if (!existingProduct.getName().equals(updatedProduct.getName())) {
	        Optional<Product> productWithSameName = productRepository.findByName(updatedProduct.getName());
	        if (productWithSameName.isPresent()) {
	            throw new IllegalArgumentException("Tên sản phẩm đã tồn tại!");
	        }
	    }

	    // Cập nhật các thông tin từ sản phẩm mới vào sản phẩm cũ
	    existingProduct.setName(updatedProduct.getName());
	    existingProduct.setDescription(updatedProduct.getDescription());
	    existingProduct.setPrice(updatedProduct.getPrice());
	    existingProduct.setQuantity(updatedProduct.getQuantity());

	    // Nếu có thay đổi hình ảnh, kiểm tra và cập nhật hình ảnh mới
	    if (updatedProduct.getImage() != null && !updatedProduct.getImage().isEmpty()) {
	        existingProduct.setImage(updatedProduct.getImage());
	        
	    }

	    // Cập nhật lại danh mục
	    existingProduct.setIdcategory(updatedProduct.getIdcategory());

	    // Lưu sản phẩm đã cập nhật vào cơ sở dữ liệu và trả về
	    return productRepository.save(existingProduct);
	}
	

	//xóa 1 sản phẩm
	public void deleteProduct(int id) {
		productRepository.deleteById(id);
	}

}
