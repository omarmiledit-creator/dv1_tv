package com.omar.tvs.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.omar.tvs.entities.User;
public interface UserRepository extends JpaRepository<User, Long> {
User findByUsername (String username);
}
