package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.modelEntity.Product;

@Repository
public interface ProductDaoJPA  extends JpaRepository<Product, Integer>{

}



