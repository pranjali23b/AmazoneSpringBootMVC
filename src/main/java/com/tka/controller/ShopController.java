package com.tka.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.tka.modelEntity.Bill;
import com.tka.modelEntity.Product;
import com.tka.service.BillService;
import com.tka.service.ProductService;

@Controller
public class ShopController {

	@Autowired
	ProductService productService;
	@Autowired
	BillService billService;
	List<Product> productCartList = new ArrayList<>();

	@ModelAttribute("productCart")
	public List<Product> createCart() {
		if (productCartList.isEmpty()) {
			productCartList = new ArrayList<>();
		}
		return productCartList;
	}

	@GetMapping("/get-shopPage")
	public String getShopPage(Model model) {
		List<Product> productList = productService.getAllProduct();
		model.addAttribute("productList", productList);
		return "shop";
	}

	@GetMapping("/add-to-cart/{id}")
	public String addToCart(@PathVariable int id, @ModelAttribute("productCart") List<Product> productCart,
			Model model) {
		Product product = productService.getProductById(id);
		System.out.println("Product > " + product);
		Product Product = new Product();
		Product.setProductId(product.productId);
		Product.setProductName(product.productName);
		Product.setCategory(product.category);
		Product.setPrice(product.price);
		productCart.add(Product);
		System.out.println("Product > " + Product);
		model.addAttribute("productCart", productCart); // ***
		System.out.println("Redirect list > " + productCart);
		productCartList.add(product);
		return "redirect:/get-shopPage";
	}

	@GetMapping("/shop-product")
	public String shopProduct(@ModelAttribute("productCart") List<Product> productCart, Model model) {
		Bill bill = new Bill();
		double totalBill = productCart.stream().mapToDouble(p -> p.getPrice()).sum();
		bill.setTotalBill(totalBill);
		billService.saveBill(bill);
		model.addAttribute("bill", bill);
		model.addAttribute("productCartList", productCart);
		System.out.println("productCart> " + productCart);
// reset new bill for new products to be added into cart .
		bill = null;
		productCart = null;
		return "bill";
	}

	@GetMapping("/shop-againPage")
	public String getShopAgain(Model model) {
		List<Product> productList = productService.getAllProduct();
		model.addAttribute("productList", productList);
		productCartList = new ArrayList<>();
		return "shop";
	}
}
