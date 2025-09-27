package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.CustomerDaoJPA;
import com.tka.modelEntity.Customer;
import com.tka.modelEntity.User;

@Service
public class CustomerServiceImpl implements CustomerService {
	@Autowired
	CustomerDaoJPA dao;

	@Override
	public String insertCustomer(Customer customer) {
		dao.save(customer);
		return customer.getUserName() + " > Inserted successful";
	}

	@Override
	public List<Customer> getAllCustomer() {
		return  dao.findAll();
	}
	
	@Override
	public void updateCustomer(Customer customer) {

	}

	@Override
	public void deleteCustomer(Customer customer) {
	}

	@Override
	public Customer getCustomer(int id) {
		return null;
	}

	@Override
	public boolean getCustomer(User user) {
		// find id by given username,pass ;
		// single entry --> databse one by one ..
		// list > filter 
		List<Customer> allCustomer = getAllCustomer();
		for(Customer c : allCustomer ) {
			if(c.getUserName().equals(user.getUserName())) {
				if(c.getPass().equals(user.getPass())) {
					return true;   // break;
				}
				
			}
		}
		return false;
	}

}
