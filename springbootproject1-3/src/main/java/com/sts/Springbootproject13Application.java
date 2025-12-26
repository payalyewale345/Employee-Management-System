package com.sts;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sts.entity.User;

import com.sts.useddao.UserDao;

@SpringBootApplication
public class Springbootproject13Application implements CommandLineRunner
{
	@Autowired
	private UserDao userdao;

	public static void main(String[] args)
	{
		SpringApplication.run(Springbootproject13Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception
	{
		//----------INSERTION------------//
		//User user1 = new User("payal","payal345@gmail.com","female","pune");
		/*User user2 = new User("dnyanu","dnyanu345@gmail.com","male","moshi");
		boolean status= userdao.insertUser(user2);
		if(status)
		{
			System.out.println("User inserted successfully");
		}
		else
		{
			System.out.println("user not inserted successfully");
		}*/
		
		//-----------UPDATION-----------//
		
		/*User user = new User("dnyanu","dnyanu345@gmail.com","female","moshi");
		boolean status1 = userdao.updateuser(user);
		if(status1)
		{
			System.out.println("user updated successfully");
		}
		else
		{
			System.out.println("user not updated successfully");
		}*/
		
		//------------Updation1------//
		User user = userdao.getuserbyemail("dnyanu345@gmail.com");
		user.setCity("delhi");
		
		boolean status = userdao.updateuser(user);
		
		if(status)
		{
			System.out.println("user updated successfully");
		}
		else
		{
			System.out.println("user not updated successfully");
		}
		
		//-------------Deletion--------------//
		
		/*boolean status = userdao.Deleteuser("payal345@gmail.com");
		if(status)
		{
			System.out.println("user deleted successfully");
		}
		else
		{
			System.out.println("user not deleted successfully");
		}*/
		
		
		//---------Select one user-----
		/*User user = userdao.getuserbyemail("dnyanu345@gmail.com");
		System.out.println("Name:" +user.getName());
		System.out.println("Email:" +user.getEmail());
		System.out.println("Gender:" +user.getGender());
		System.out.println("city:" +user.getCity());*/
		
		//------Select all users-------------
		List<User> list = userdao.getAllUsers();
		for(User user1 : list)
		{
			System.out.println("Name:" +user1.getName());
			System.out.println("Email:" +user1.getEmail());
			System.out.println("Gender:" +user1.getGender());
			System.out.println("city:" +user1.getCity());
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
}
