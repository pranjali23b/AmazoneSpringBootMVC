package com.tka.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tka.modelEntity.Bill;

@Service
public interface BillService {
	String saveBill(Bill bill) ;
	Bill getBillById(int  id) ;
	String deleteBill(Bill bill) ;
	List <Bill> getAllBill() ;
}
