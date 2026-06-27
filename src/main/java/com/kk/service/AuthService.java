package com.kk.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kk.dto.LoginDTO;
import com.kk.dto.RegisterDTO;
import com.kk.entity.User;
import com.kk.exception.UserAlreadyExistException;
import com.kk.exception.UserNotFoundException;
import com.kk.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository repo;
	private final PasswordEncoder passwordEncoder;
	
	public User registerUser(RegisterDTO dto) {

		if (repo.existsByEmail(dto.getEmail())) {
			throw new UserAlreadyExistException("Email already exists");
		}
		
		User user = new User();
		
		user.setUsername(dto.getUsername());
		user.setEmail(dto.getEmail());
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
	
		repo.save(user);
		
		return user;
	}
	
	public User authenticate(LoginDTO dto) {
		
		User user = repo.findByEmail(dto.getEmail()).orElseThrow(() ->
						new UserNotFoundException("User not found Excpetion"));
		
		if (user == null) {
			return null;
		}
		
		boolean passwordCheck = passwordEncoder.matches(dto.getPassword(), user.getPassword());
		
		if (passwordCheck) {
			return user;
		}else {
			return null;
		}
	}
	
}
