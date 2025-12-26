package com.ems.exception;

public class ResourceNotFoundException extends RuntimeException
{
	private static final long serialVersionUID = 1L;

	public ResourceNotFoundException(String message)
	{
		super(message);
	}
}

//when employee/department not found service throw this and global handler catches this
