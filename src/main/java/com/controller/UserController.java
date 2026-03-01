package com.controller;

import java.util.List;

import com.entity.User;
import com.service.UserService;

public class UserController {

	UserService service=new UserService();
	
	public String saveUser(User user)
	{
		return service.saveUSer(user);
	}
	
	public String updateUser(User user)
	{
		return service.updateUser(user);
	}
	
	public List<User> getAllUsers()
	{
		return service.getAllUsers();
				
	}
	
	public String deleteUser(int id)
	{
		return service.deleteUser(id);
	}
	
}
