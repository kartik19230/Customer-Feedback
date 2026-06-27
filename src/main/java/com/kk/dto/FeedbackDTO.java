package com.kk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class FeedbackDTO {

	@NotBlank(message = "feedback is required")
	@Size(min = 10,message = "minimum 10 characters are required")
	private String feedback;
}
