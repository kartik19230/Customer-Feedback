package com.kk.Controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kk.dto.FeedbackDTO;
import com.kk.entity.Feedback;
import com.kk.entity.User;
import com.kk.service.FeedbackService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

	private final FeedbackService service;

	@GetMapping("feedback-form")
	public String feedbackForm(Model model,HttpSession session) {
		
		User user = (User) session.getAttribute("user");

		if (user == null) {
			return "loginIfRegister";
		}
		
		Page<Feedback> feedbacks = service.feedbackList(user,1);
		model.addAttribute("feedback", feedbacks);

		return "feedback";
	}

	@GetMapping("/add")
	public String feedbackFormPage(Model model, HttpSession session) {

		User user = (User) session.getAttribute("user");

		if (user == null) {
			return "loginIfRegister";
		}

		model.addAttribute("feedbackDTO", new FeedbackDTO());

		return "feedback-form";
	}

	@PostMapping("/addFeedback")
	public String addFeedback(@Valid @ModelAttribute("feedbackDTO") FeedbackDTO dto, BindingResult result,
			HttpSession session, Model model) {

		if (result.hasErrors()) {
			return "feedback";
		}

		User user = (User) session.getAttribute("user");

		if (user == null) {
			return "loginIfRegister";
		}

		service.addFeedback(dto);

		return "feedback";
	}
}
