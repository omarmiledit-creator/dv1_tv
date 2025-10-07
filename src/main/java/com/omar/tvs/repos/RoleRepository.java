package com.omar.tvs.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.omar.tvs.entities.Role;
public interface RoleRepository extends JpaRepository<Role, Long> {
Role findByRole(String role);
}