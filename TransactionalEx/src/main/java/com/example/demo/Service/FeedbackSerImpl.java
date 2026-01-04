package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Feedback;
import com.example.demo.Repo.FeedbackRepo;

import jakarta.transaction.Transactional;
import jakarta.transaction.Transactional.TxType;
@Service
public class FeedbackSerImpl implements FeedbackService{
	
	@Autowired
	FeedbackRepo feedbackRepo;

	@Override
	@Transactional(value = TxType.REQUIRES_NEW)
	public void saveFeedback(Feedback feedback) {
		System.out.println(10/0);
		feedbackRepo.save(feedback);
	}

}
