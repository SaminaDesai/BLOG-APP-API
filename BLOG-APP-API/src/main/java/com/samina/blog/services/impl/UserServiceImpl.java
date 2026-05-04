package com.samina.blog.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.samina.blog.entities.User;
import com.samina.blog.exceptions.ResourceNotFoundException;
import com.samina.blog.payloads.UserDto;
import com.samina.blog.repositories.UserRepo;
import com.samina.blog.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	
//	UserServiceImpl
//	Takes data from controller
//	Processes it
//	Talks to database (via repository)
	
	@Autowired //Spring automatically gives you an object of UserRepo
	private UserRepo userRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public UserDto createUser(UserDto userDto) {
		
		User user = this.dtoToUser(userDto);
		User savedUser = this.userRepo.save(user);
		// TODO Auto-generated method stub
		return this.userToDto(savedUser);
	}

	
	    // ✅ UPDATE USER
	    @Override
	    public UserDto updateUser(UserDto userDto, Integer userId) {

	        User user = this.userRepo.findById(userId)
	        		.orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));;

	        user.setName(userDto.getName());
	        user.setEmail(userDto.getEmail());
	        user.setPassword(userDto.getPassword());
	        user.setAbout(userDto.getAbout());

	        User updatedUser = this.userRepo.save(user);

	        return this.userToDto(updatedUser);
	    }

	    // ✅ GET USER BY ID
	    @Override
	    public UserDto getUserById(Integer userId) {

	    	 User user = this.userRepo.findById(userId)
		        		.orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));;


	        return this.userToDto(user);
	    }

	    // ✅ GET ALL USERS
	    @Override
	    public List<UserDto> getAllUsers() {

	        List<User> users = this.userRepo.findAll();

	        return users.stream()
	                .map(this::userToDto)
	                .collect(Collectors.toList());
	    }

	    // ✅ DELETE USER
	    @Override
	    public void deleteUser(Integer userId) {

	    	 User user = this.userRepo.findById(userId)
		        		.orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));;


	        this.userRepo.delete(user);
	    }

	
	
	private User dtoToUser(UserDto userDto)
	{
		User user = this.modelMapper.map(userDto, User.class);

//		user.setId(userDto.getId());
//		user.setName(userDto.getName());
//		user.setEmail(userDto.getEmail());
//		user.setPassword(userDto.getPassword());
//		user.setAbout(userDto.getAbout());
		return user;
		
	}
	
	public UserDto userToDto(User user)
	{
		UserDto userDto = this.modelMapper.map(user, UserDto.class);

//		userDto.setId(user.getId());
//		userDto.setName(user.getName());
//		userDto.setEmail(user.getEmail());
//		userDto.setPassword(user.getPassword());
//		userDto.setAbout(user.getAbout());
		return userDto;
	}

}
