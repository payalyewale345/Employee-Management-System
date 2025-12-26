package com.sts.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sts.beans.Student;

@Configuration

public class AppConfig {
	
	@Bean
	public CommandLineRunner cmdlineRunner()
	{
		return new CommandLineRunner()
				{

					@Override
					public void run(String... args) throws Exception 
					{
						student().displaystudentdetails();
						
						
						
					}
				};
				
	}
	
	@Bean
	public Student student()
	{
		return new Student("payal",101,5);
	}
	

}
