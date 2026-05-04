package com.samina.blog.payloads;

//userDTO class is used to transfer data .

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter

public class UserDto {

	private Integer id;

	@NotBlank(message = "Name is required")
//	@Size(min=3,message = "Username must be min of 3 characters!!!")
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	@NotBlank(message = "Password is required")
	private String password;   // ⚠️ fix naming also

	@NotBlank(message = "About is required")
	private String about;

}
