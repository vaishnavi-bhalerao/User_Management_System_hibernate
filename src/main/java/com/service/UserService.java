package com.service;

import java.util.List;

import com.dao.UserDao;
import com.entity.User;

public class UserService {

	UserDao dao=new UserDao();
	
	public String saveUSer(User user)
	{
		return dao.saveUser(user);
	}
	
	public String updateUser(User user)
	{
		return dao.updateUser(user);
	}
	
	public List<User> getAllUsers()
	{
		return dao.getAllUsers();
	}
	
	public String deleteUser(int id)
	{
		return dao.deleteUser(id);
	}
}
