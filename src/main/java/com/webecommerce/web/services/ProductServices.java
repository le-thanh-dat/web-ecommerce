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
        if (duplicate.isPresent() && duplicate.get().getID() != product.getID()) {
            throw new IllegalArgumentException("Tên sản phẩm đã tồn tại!");
        }
        return productRepository.save(product);
    }
    //cập nhật 1 sản phẩm
    public Product updateProduct(int id, Product updatedProduct) {
        Product existingProduct = getProductById(id);
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        existingProduct.setImage(updatedProduct.getImage());
        existingProduct.setIdcategory(updatedProduct.getIdcategory());

        return productRepository.save(existingProduct);
    }
    //xóa 1 sản phẩm
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

}
