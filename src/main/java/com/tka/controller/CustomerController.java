package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.tka.modelEntity.Customer;
import com.tka.modelEntity.User;
import com.tka.service.CustomerService;

@Controller
public class CustomerController {
	@Autowired
	CustomerService customerService; // interface
	String msg;

	@PostMapping("/register")
	public String insertCustomer(@ModelAttribute Customer customer, Model model) {
		msg = customerService.insertCustomer(customer);
		model.addAttribute("msg", msg);
		return "home";
	}

	@GetMapping("/view-customers")
	public String getAllCustomer(Model model) {
		List<Customer> customerList = customerService.getAllCustomer();
		model.addAttribute("customerList", customerList);
		return "allCustomerDetails"; // .jsp
	}

	@PostMapping("/verify-login") // Raj , 123
	public String verifyLogin(@ModelAttribute User user, Model model) {

		boolean isValid = customerService.getCustomer(user);
		if (isValid) {
			msg = user.getUserName() + " >  Login Successfull ";
			model.addAttribute("msg", msg);
			return "home";
		} else {
			msg = user.getUserName() + " >  Login failed ";
			model.addAttribute("msg", msg);
			return "login";
		}

	}

}
