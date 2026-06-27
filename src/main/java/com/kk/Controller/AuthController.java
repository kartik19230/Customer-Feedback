package com.kk.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kk.dto.LoginDTO;
import com.kk.dto.RegisterDTO;
import com.kk.entity.User;
import com.kk.service.AuthService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthService service;
	
	@GetMapping("/register")
	public String registerForm(Model model) {
		
		model.addAttribute("registerDTO",new RegisterDTO());
		
		return "register";
	}

	@PostMapping("/register")
	public String register(@Valid @ModelAttribute RegisterDTO dto,BindingResult result,Model model) {
		
		if (result.hasErrors()) {
			return "register";
		}
		
		User user = service.registerUser(dto);
		
		model.addAttribute("loginDTO", new LoginDTO()); 
	    return "login"; // returns login.jsp
	}
	
	@GetMapping("/loginIfRegister")
	public String login(Model model) {
		
		model.addAttribute("loginDTO", new LoginDTO());
		return "login";
	}

	@PostMapping("/login")
	public String login(@Valid @ModelAttribute("loginDTO") LoginDTO dto,BindingResult result,HttpSession session) {
		
		if (result.hasErrors()) {
			return "login";
		}

		User user = service.authenticate(dto);
		
		if (user == null) {

		    result.reject("login failed", "Invalid Email or Password");

		    return "login";
		}
		
		session.setAttribute("user", user);
		
		return "redirect:/user/feedback-form";

	}
}
