package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.modelEntity.Customer;

@Repository
public interface CustomerDaoJPA  extends JpaRepository<Customer, Integer>{

}



