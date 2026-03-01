package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateConfig;
import com.entity.User;

public class UserDao {

	SessionFactory sessionFactory=HibernateConfig.getSessionFactory();
	
	public String saveUser(User user)
	{
		Session session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
		session.save(user);
		transaction.commit();
		session.close();
		
		return "User Saved Successfully......!";
	}
	public String updateUser(User user)
	{
		Session session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
	
		User exisistinguser=session.get(User.class, user.getId());
		exisistinguser.setId(user.getId());
		exisistinguser.setEmail(user.getEmail());
		exisistinguser.setName(user.getName());
		exisistinguser.setPassword(user.getPassword());
		exisistinguser.setCity(user.getCity());
	
		session.update(exisistinguser);
		transaction.commit();
		session.close();
		
		return "Employee Updated Successfully";
	}
	
	public List<User> getAllUsers()
	{
		Session session=sessionFactory.openSession();
		List<User> users=session.createQuery("from User").list();
		if(users.isEmpty())
		{
			System.out.println("Users not present");
			System.out.println("--------------------------------------------");

		}
		session.close();
		
		return users;
	}
	
	public String deleteUser(int id)
	{
		Session session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
		User user=session.get(User.class, id);
		session.delete(user);
		transaction.commit();
		session.close();
		
		return "User Deleted Successfully.....!";
	}
}
