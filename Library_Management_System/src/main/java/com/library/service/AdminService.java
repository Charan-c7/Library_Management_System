package com.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.AdminInformationdao;
@Service
public class AdminService 
{
	@Autowired
	AdminInformationdao adminInformationdao;
	
	public boolean adminLogin(String emailid, String password)
	{
		return adminInformationdao.selectAdminDataByUsingEmailidAndPassword(emailid, password);
	}
}
