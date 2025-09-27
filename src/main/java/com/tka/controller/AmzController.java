package com.tka.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class AmzController {

	@GetMapping("/")
	public String getHomePage(){
		return "home";    // .jsp 
	}
	
	@GetMapping("/get-loginPage")
	public String getLoginPage(){
		return "login";    // .jsp 
	}
	
	@GetMapping("/get-addProductPage")
	public String getAddProductPage(){
		return "addProduct";    // .jsp 
	}
	
	@GetMapping("/get-signupPage")
	public String getSignUpPage(){
		return "signup";    // .jsp 
	}
	 
	@GetMapping("/view-orders")
	public String viewOrdersDetails(){
		return "orders";    // .jsp 
	}
	
	@GetMapping("/view-bill")
	public String viewBillsDetails(){
		return "bill";    // .jsp 
	}
	
	@GetMapping("/logout")
	public String logout(Model model){
		model.addAttribute("msg","Logout Successful");
		return "home";    // .jsp 
	}
	
	 
	
}
