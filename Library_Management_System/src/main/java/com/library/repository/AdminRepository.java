package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entity.AdminInformation;

public interface AdminRepository extends JpaRepository<AdminInformation, Integer>
{
	boolean existsByEmailidAndPassword(String emailid,String password);
}
