package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.ProductDaoJPA;
import com.tka.modelEntity.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductDaoJPA dao;

	@Override
	public String addProduct(Product product) {
		Product saveProduct = dao.save(product);
		if (saveProduct != null)
			return product.getProductName() + " successfully added ";
		else
			return product.getProductName() + " failed to add ... ";
	}

	@Override
	public String updateProduct(Product product) {
		Product updateProduct = dao.save(product);
		if (updateProduct != null)
			return product.getProductName() + " update successfully ";
		else
			return product.getProductName() + " update failed ... ";
	}

	@Override
	public String deleteProduct(Product product) {
		dao.delete(product);
		return null;

	}

	@Override
	public Product getProductById(int id) {
		System.err.println("in > service ..getProductById  ");
		return dao.getById(id);
	}

	@Override
	public List<Product> getAllProduct() {
		return dao.findAll();
	}

}
