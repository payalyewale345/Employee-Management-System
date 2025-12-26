package com.ems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.entity_model.User;

public interface UserRepository extends JpaRepository<User,Long>
{
	Optional<User> findByUsername(String username);
}
