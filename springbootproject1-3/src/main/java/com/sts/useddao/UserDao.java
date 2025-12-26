package com.sts.useddao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.sts.entity.User;

@Repository
public class UserDao
{
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	public boolean insertUser(User user)
	{
		
		boolean status = false;
		try
		{
			String insert_sql_query= "Insert INTO Users(name,email,gender,city) VALUES (?,?,?,?)";
			int count=jdbcTemplate.update(insert_sql_query,user.getName(),user.getEmail(),user.getGender(),user.getCity());
			
			if(count>0)
			{
				status=true;
			}
			else
			{
				status=false;
			}
		}
		catch(Exception e)
		{
			status=false;
			e.printStackTrace();
		}
		return status;
	}
	
	public boolean updateuser(User user)
	{
		boolean status=false;
		try
		{
			String update_sql_query = "UPDATE Users SET name=?,email=?,gender=?,city=?";
			int count=jdbcTemplate.update(update_sql_query,user.getName(),user.getEmail(),user.getGender(),user.getCity());
			
			if(count>0)
			{
				status=true;
			}
			else
			{
				status=false;
			}
			
		}
		catch(Exception e)
		{
			status=false;
			e.printStackTrace();
		}
		
		return status;
		
	}
	
	public boolean Deleteuser(String email)
	{
		boolean status=false;
		try
		{
			String delete_sql_query = "DELETE FROM Users WHERE email=?";
			int count=jdbcTemplate.update(delete_sql_query,email);
			
			if(count>0)
			{
				status=true;
			}
			else
			{
				status=false;
			}
			
		}
		catch(Exception e)
		{
			status=false;
			e.printStackTrace();
		}
		
		return status;
		
	}
	
	public User getuserbyemail(String email)
	{
		String Select_sql_query = "SELECT * from Users Where email = ?";
		return jdbcTemplate.queryForObject(Select_sql_query,new UserRowMapper(),email);
	}
	
	public List<User> getAllUsers()
	{
		String Select_sql_query = "SELECT * FROM Users ";
		return jdbcTemplate.query(Select_sql_query,new UserRowMapper());
	}
	
	public static final class UserRowMapper implements RowMapper<User>
	{

		@Override
		public User mapRow(ResultSet rs, int rowNum) throws SQLException
		{
			User user = new User();
			user.setName(rs.getString("name"));
			user.setEmail(rs.getString("email"));
			user.setGender(rs.getString("gender"));
			user.setCity(rs.getString("city"));
			return user;
			
			
			
		}
		
		
	}

	
	
}