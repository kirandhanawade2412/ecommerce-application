package com.app.ecom_application.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.ecom_application.dto.AddressDto;
import com.app.ecom_application.dto.UserRequest;
import com.app.ecom_application.dto.UserResponse;
import com.app.ecom_application.model.Address;
import com.app.ecom_application.model.User;
import com.app.ecom_application.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	
//	private  List<User> userList=new ArrayList<>();
	private Long nextId=1L;
	
	public List<UserResponse>  fetchAllUsers()
	{
		return userRepository.findAll().stream()
				.map(this::mapToUserResponse)
				.collect(Collectors.toList());
	}
	
	public void addUser(UserRequest userRequest){
		
		User user=new User();
		updateUserFromRequest(user,userRequest);
		userRepository.save(user);
	}

	private void updateUserFromRequest(User user, UserRequest userRequest) {

		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
		
		if(userRequest.getAddress()!=null)
		{
			Address address=new Address();
			address.setStreet(userRequest.getAddress().getStreet());
			address.setCountry(userRequest.getAddress().getCountry());
			address.setCity(userRequest.getAddress().getCity());
			address.setState(userRequest.getAddress().getState());
			address.setZipcode(userRequest.getAddress().getZipcode());
			user.setAddress(address);

			
		}
	}

	public Optional<UserResponse> fetchUser(Long id) {
		return userRepository.findById(id)
				.map(this::mapToUserResponse);
	
	}

	public boolean updateUser(Long id,UserRequest updatedUserRequest)
	{
		return userRepository.findById(id)
				.map(existingUser ->{
					updateUserFromRequest(existingUser, updatedUserRequest);
					userRepository.save(existingUser);
					return true;
				}).orElse(false);
	}
	
	private UserResponse mapToUserResponse(User user)
	{
		UserResponse response=new UserResponse();
		response.setId(String.valueOf(user.getId()));
		response.setFirstName(user.getFirstName());
		response.setLastName(user.getLastName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole());
		
		if(user.getAddress()!=null)
		{
			AddressDto addresssDto=new AddressDto();
			addresssDto.setStreet(user.getAddress().getStreet());
			addresssDto.setCity(user.getAddress().getCity());
			addresssDto.setState(user.getAddress().getState());
			addresssDto.setCountry(user.getAddress().getCountry());
			addresssDto.setZipcode(user.getAddress().getZipcode());
			response.setAddress(addresssDto);			
		}
		
		return response;
	}
	
}





















































































