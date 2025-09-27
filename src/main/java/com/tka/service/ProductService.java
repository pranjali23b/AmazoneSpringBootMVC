package com.tka.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tka.modelEntity.Product;

@Service
public interface ProductService {

	String addProduct(Product Product) ;
	String updateProduct(Product Product) ;
	String deleteProduct(Product Product) ;
	Product getProductById(int  id) ;
	List <Product> getAllProduct() ;
}
