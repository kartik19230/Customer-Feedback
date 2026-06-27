package com.kk.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kk.dto.FeedbackDTO;
import com.kk.entity.Feedback;
import com.kk.entity.User;
import com.kk.repository.FeedbackRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackService {
	
	private final FeedbackRepository feedbackRepo;

	public void addFeedback(FeedbackDTO dto) {
		
		Feedback feedback = new Feedback();
		feedback.setFeedback(dto.getFeedback());
		
		feedbackRepo.save(feedback);
	}
	
	public Page<Feedback> feedbackList(User user,int pagenumber){
		
		Pageable pageable = PageRequest.of(1, 5);
		Page<Feedback> feedbacks = feedbackRepo.findByUser(user,pageable);
		
		return feedbacks;
	}
}
