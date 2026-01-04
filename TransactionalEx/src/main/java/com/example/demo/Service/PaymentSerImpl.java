package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Payment;
import com.example.demo.Repo.PaymentRepo;

import jakarta.transaction.Transactional;
import jakarta.transaction.Transactional.TxType;
@Service
public class PaymentSerImpl implements PaymentService{
	
	@Autowired
	PaymentRepo paymentRepo;

	@Override
	@Transactional(value = TxType.REQUIRED)
	public void savePayment(Payment payment) {
	paymentRepo.save(payment);
		
	}

}
