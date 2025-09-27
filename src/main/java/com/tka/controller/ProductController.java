package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tka.modelEntity.Product;
import com.tka.service.ProductService;

@Controller
public class ProductController {
	@Autowired
	ProductService productService; // interface

	@Autowired
	Product product; // interface
	String msg;

	@PostMapping("/add-product")
	public String addProduct(@ModelAttribute Product product, Model model) {
		product.setImgPath("/resources/images/" + product.productName.toLowerCase() + ".jpeg");
		msg = productService.addProduct(product);
		model.addAttribute("msg", msg);
		return "allProductDetails";
	}

	@GetMapping("/get-updateProductPage/{id}") // /2 @PathVariable
	public String getUpdateProduct(@PathVariable int id, Model model) {
		System.err.println("in > Controller > getUpdateProduct " + id);
		Product product = productService.getProductById(id);
		model.addAttribute("product", product); // from db
		return "updateProduct";// .jsp
	}

	@PostMapping("/update-product")
	public String updateProduct(@ModelAttribute Product product, Model model) {
		msg = productService.updateProduct(product);
		model.addAttribute("msg", msg);
		List<Product> productList = productService.getAllProduct();
		model.addAttribute("productList", productList);
		return "allProductDetails"; // .jsp
	}

	@DeleteMapping("/delete-product")
	public String deleteProduct(int id, Model model) {
		msg = productService.deleteProduct(product);
		model.addAttribute("msg", msg);
		return "allProductDetails";
	}

	@GetMapping("/view-products")
	public String getAllProduct(Model model) {
		List<Product> productList = productService.getAllProduct();
		model.addAttribute("productList", productList);
		return "allProductDetails"; // .jsp
	}

}
