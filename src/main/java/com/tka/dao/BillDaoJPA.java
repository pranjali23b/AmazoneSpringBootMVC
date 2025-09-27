package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.modelEntity.Bill;

public interface BillDaoJPA  extends JpaRepository<Bill, Integer>{

}

