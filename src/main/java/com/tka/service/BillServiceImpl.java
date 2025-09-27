package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.BillDaoJPA;
import com.tka.modelEntity.Bill;

@Service
public class BillServiceImpl implements BillService {

	@Autowired
	BillDaoJPA dao;

	@Override
	public String saveBill(Bill bill) {
		Bill savedBill = dao.save(bill);
		return savedBill.toString();
	}

	@Override
	public Bill getBillById(int id) {
		return  dao.getById(id);
	}

	@Override
	public String deleteBill(Bill bill) {
		 dao.delete(bill);
		return null;
	}

	@Override
	public List<Bill> getAllBill() {
		return dao.findAll();
	}

}
