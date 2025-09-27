package com.tka.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tka.modelEntity.Customer;
import com.tka.modelEntity.User;

@Service
public interface CustomerService {

	String insertCustomer(Customer customer) ;
	void updateCustomer(Customer customer) ;
	void deleteCustomer(Customer customer) ;
	Customer getCustomer(int  id) ;
	List <Customer> getAllCustomer() ;
	boolean getCustomer(User user);
}
