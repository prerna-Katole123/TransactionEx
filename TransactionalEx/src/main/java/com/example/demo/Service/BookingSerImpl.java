package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.BookingDto;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.Feedback;
import com.example.demo.Entity.Payment;
import com.example.demo.Repo.BookingRepo;

import jakarta.transaction.Transactional;
import jakarta.transaction.Transactional.TxType;
@Service
public class BookingSerImpl implements BookingService{
	@Autowired
	BookingRepo bookingRepo;
	
	@Autowired
	PaymentService paymentService;
	
	@Autowired
	FeedbackService feedbackService;

	@Override
	@Transactional(value = TxType.REQUIRED)
	public void saveBookingDetails(BookingDto bookingDto) {
		try {
		Booking booking=new Booking();
		booking.setAmount(bookingDto.getAmount());
		booking.setDate(bookingDto.getDate());
		bookingRepo.save(booking);
		
		Payment payment=new Payment();
		
		payment.setPaymentDetails(bookingDto.getPaymentDetails());
		//System.out.println(10/0);
		paymentService.savePayment(payment);
		
		Feedback feedback=new Feedback();
		feedback.setReview(bookingDto.getReview());
		//System.out.println(10/0);
		feedbackService.saveFeedback(feedback);
		}catch(Exception e) {
			System.out.println("exception");
		}
	}

}
