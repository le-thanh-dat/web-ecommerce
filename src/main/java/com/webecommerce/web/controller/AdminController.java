package com.webecommerce.web.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import com.webecommerce.web.model.Category;
import com.webecommerce.web.model.Product;
import com.webecommerce.web.repository.CategoryRepository;
import com.webecommerce.web.repository.ProductRepository;
import com.webecommerce.web.services.CategoryService;
import com.webecommerce.web.services.ProductServices;




@Controller
@RequestMapping("/admin")

public class AdminController {
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private ProductServices productService;
	@Autowired
	private CategoryRepository categoryRepository;

	//localhost:5000/admin
	@GetMapping("")
	public String admin() {
		return "admin/indexAdmin";
	}
	//SẢN PHẨM (PRODUCT)
	@GetMapping("/add_product")
	public String addproduct(Model model) {
		List<Category> categories = categoryService.getAllCategories();
		model.addAttribute("categories", categories);
		return "admin/add_product";

	}
	
	// thêm sản phẩm

	@PostMapping("/saveProduct")
	public String saveProduct(@RequestParam("quantity") int quantity,
			@RequestParam("title") String title,
			@RequestParam("description") String description,
			@RequestParam("price") double price,
			@RequestParam("category") int categoryId,
			@RequestParam("file") MultipartFile file,
			RedirectAttributes redirectAttributes) {

		try {
			Product product = new Product();
			product.setName(title);
			product.setDescription(description);
			product.setPrice(price);
			product.setQuantity(quantity); // mặc định là 0, có thể sửa nếu cần

			// Xử lý ảnh
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				String uploadDir = System.getProperty("user.dir") + "/uploads/images/";
				Path uploadPath = Paths.get(uploadDir);
				if (!Files.exists(uploadPath)) {
					Files.createDirectories(uploadPath);
				}

				Path filePath = uploadPath.resolve(fileName);
				System.out.println(filePath.toAbsolutePath());//in ra đường dẫn lưu ảnh
				Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
				product.setImage(fileName);
			} else {
				product.setImage(null); // đặt ảnh mặc định
			}

			// Gán danh mục
			Category category = categoryRepository.findById(categoryId)
					.orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));
			product.setIdcategory(category);

			// Gọi service để lưu
			productService.createProduct(product);

			redirectAttributes.addFlashAttribute("success", "Thêm sản phẩm thành công!");
		}catch (IllegalArgumentException e) {
			System.err.println("LỖI: " + e.getMessage());
			redirectAttributes.addFlashAttribute("error", e.getMessage()); 
		}

		catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Lỗi khi thêm sản phẩm " + e.getMessage());

		}

		return "redirect:/admin/add_product";
	}
	//đổ sản phẩm
	@GetMapping("/edit")
	public String showAllProducts(Model model) {
		List<Product> products = productService.getAllproduct();
		model.addAttribute("products", products);
		List<Category> categories = categoryService.getAllCategories();
		model.addAttribute("categories", categories);
		return "admin/edit"; 
	}

	//xóa sản phẩm 
	@GetMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
		productService.deleteProduct(id);
		redirectAttributes.addFlashAttribute("success", "Xóa sản phẩm thành công!");
		return "redirect:/admin/edit";
	}
	
	// Hàm xử lý cập nhật sản phẩm
	
	@PostMapping("/update")
	public String updateProduct(
	        @RequestParam("id") int id,
	        @RequestParam("name") String name,
	        @RequestParam("description") String description,
	        @RequestParam("price") double price,
	        @RequestParam("quantity") int quantity,
	        @RequestParam("idcategory") int categoryId,
	        @RequestParam("image") MultipartFile imageFile,
	        RedirectAttributes redirectAttributes
	) {
	    try {
	        // Lấy sản phẩm gốc từ DB
	        Product existingProduct = productService.getProductById(id);

	        // Cập nhật các trường từ form
	        existingProduct.setName(name);
	        existingProduct.setDescription(description);
	        existingProduct.setPrice(price);
	        existingProduct.setQuantity(quantity);

	        // Xử lý ảnh nếu có chọn mới
	        if (imageFile != null && !imageFile.isEmpty()) {
	            String originalFilename = imageFile.getOriginalFilename();
	            if (originalFilename != null && !originalFilename.isBlank()) {
	                String fileName = originalFilename;
	                String uploadDir = System.getProperty("user.dir") + "/uploads/images/";
	                Path uploadPath = Paths.get(uploadDir);

	                // Tạo thư mục nếu chưa có
	                if (!Files.exists(uploadPath)) {
	                    Files.createDirectories(uploadPath);
	                }

	                try (InputStream inputStream = imageFile.getInputStream()) {
	                    Path filePath = uploadPath.resolve(fileName);
	                    Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
	                    existingProduct.setImage(fileName); // Gán đường dẫn ảnh
	                    System.out.println("Ảnh đã lưu tại: " + filePath.toAbsolutePath());
	                } catch (IOException ioEx) {
	                    ioEx.printStackTrace();
	                    redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu ảnh: " + ioEx.getMessage());
	                    return "redirect:/admin/edit";
	                }
	            }
	        }

	        // Cập nhật danh mục
	        Category category = categoryRepository.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));
	        existingProduct.setIdcategory(category);

	        // Cập nhật sản phẩm
	        productService.updateProduct(id, existingProduct);
	        redirectAttributes.addFlashAttribute("success", "Cập nhật sản phẩm thành công!");
	    } catch (Exception e) {
	        e.printStackTrace();
	        redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
	    }

	    return "redirect:/admin/edit";
	}




	//DANH MỤC (CATEGORY)

	//đổ danh mục
	@GetMapping("/category")
	public String category(Model model) {
		model.addAttribute("category", new Category());// from thêm
		List<Category> categories = categoryService.getAllCategories();
		model.addAttribute("categories", categories);//đổ danh mục
		return "/admin/category";
	}


	// thêm danh mục 
	@PostMapping("/saveCategory")
	public String saveCategory(@ModelAttribute("category") Category category,
			RedirectAttributes redirectAttributes,
			Model model) {
		try {
			categoryService.addCategory(category);
			redirectAttributes.addFlashAttribute("success", "Thêm danh mục thành công!");
			return "redirect:/admin/category";
		} catch (IllegalArgumentException e) {
			model.addAttribute("error", e.getMessage());
			model.addAttribute("categories", categoryService.getAllCategories());
			return "admin/category";
		}
	}
	//xóa danh mục
	@GetMapping("/deleteCategory/{id}")
	public String deleteCategory(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
		categoryService.deleteCategory(id);
		redirectAttributes.addFlashAttribute("success", "Xóa danh mục thành công!");
		return "redirect:/admin/category";
	}
	//cập nhật danh mục
	@PostMapping("/updateCategory")
	public String updateCategory(@ModelAttribute Category category,
			RedirectAttributes redirectAttributes,
			Model model) {
		try {
			categoryService.updateCategory(category);
			redirectAttributes.addFlashAttribute("success", "Cập nhật danh mục thành công!");
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("error", e.getMessage());
		}
		return "redirect:/admin/category";
	}

	//KẾT THÚC (CATEGORY)

	@GetMapping("/orderAdmin")
	public String orderadmin() {
		return "/admin/orderAdmin";
	}



	@GetMapping("/user")
	public String user() {
		return "/admin/user";
	}


}
