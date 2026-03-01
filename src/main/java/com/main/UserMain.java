package com.main;

import java.util.List;
import java.util.Scanner;

import com.controller.UserController;
import com.entity.User;

public class UserMain {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		UserController controller=new UserController();

		while(true)
		{
			System.out.println("1.Save User\n2.Update User\n3.Get All Users\n4.Delete User\n5.Exit");
			System.out.println("Enter Choice -> ");
			int choice=sc.nextInt();
			
			if(choice==1)
			{
				
				System.out.println("Enter Id -> ");
				int id=sc.nextInt();
				System.out.println("Enter Name -> ");
				String name=sc.next();
				System.out.println("Enter Email -> ");
				String email=sc.next();
				System.out.println("Enter Password -> ");
				String password=sc.next();
				System.out.println("Enter City");
				String city=sc.next();
				
				User user=new User();
				
				user.setId(id);
				user.setName(name);
				user.setEmail(email);
				user.setPassword(password);
				user.setCity(city);
				
				String msg=controller.saveUser(user);
				System.out.println(msg);
				System.out.println("--------------------------------------------");

			}
			else if(choice==2)
			{
				System.out.println("Enter Id -> ");
				int id=sc.nextInt();
				System.out.println("Enter Name -> ");
				String name=sc.next();
				sc.nextLine();

				System.out.println("Enter Email -> ");
				String email=sc.next();
				System.out.println("Enter Password -> ");
				String password=sc.next();
				System.out.println("Enter City");
				String city=sc.next();
				
				User user=new User();
				
				user.setId(id);
				user.setName(name);
				user.setEmail(email);
				user.setPassword(password);
				user.setCity(city);
				
				String msg=controller.updateUser(user);
				System.out.println(msg);
				System.out.println("--------------------------------------------");

			}
			else if(choice==3)
			{
				List<User> users=controller.getAllUsers();
				
				
					for(User user:users)
					{
						System.out.println("Id       : "+user.getId());
						System.out.println("Name     : "+user.getName());
						System.out.println("Email    : "+user.getEmail());
						System.out.println("Password : "+user.getPassword());
						System.out.println("City     : "+user.getCity());
						
						
						System.out.println("--------------------------------------------");
					}
				
			}
				else if(choice==4)
				{
					System.out.println("Enter Id -> ");
					int id=sc.nextInt();
					String msg=controller.deleteUser(id);
					System.out.println(msg);
					System.out.println("--------------------------------------------");

				}
				else if(choice==5)
				{
					System.out.println("--------------------------------------------");

					break;

				}
			}
		}
	}

