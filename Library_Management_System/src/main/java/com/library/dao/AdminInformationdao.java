package com.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.repository.AdminRepository;
@Repository
public class AdminInformationdao 
{
	@Autowired
	AdminRepository adminRepository;
	
	public boolean selectAdminDataByUsingEmailidAndPassword(String emailid, String password)
	{
		return adminRepository.existsByEmailidAndPassword(emailid, password);
	}
}
