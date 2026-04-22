package com.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.UserRequestDto;
import com.user.dto.UserResponseDto;
import com.user.entity.User;
import com.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService 
{
	@Autowired  private UserRepository userRepository;
	@Autowired private ModelMapper mapper;

	public UserResponseDto saveUser(UserRequestDto userRequestDto) 
	{
		User user = mapper.map(userRequestDto, User.class);
		User userSaved = userRepository.save(user);
		UserResponseDto response = mapper.map(userSaved, UserResponseDto.class);
		return response;
	}
	
	public List<UserResponseDto> getList() 
	{
		List<User> users = userRepository.findAll();
		/*List<UserResponseDto> userList = new ArrayList<>();
		for(User user: users)
		{
			userList.add(mapper.map(user, UserResponseDto.class));
		}*/
		List<UserResponseDto> userList = users.stream().
				map(user->mapper.map(user, UserResponseDto.class)).
				collect(Collectors.toList());
		return userList;
	}

	public UserResponseDto getUserById(long id) 
	{
		User user = userRepository.findById(id).orElse(null);
		if(user == null)
			return null;
		return mapper.map(user, UserResponseDto.class);
	}
}
