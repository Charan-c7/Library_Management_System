package com.library.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.UserInformationdao;
import com.library.dto.UserInformationdto;
import com.library.entity.UserInformation;
@Service
public class UserService
{
	@Autowired
	UserInformationdao userInformationdao;
	@Autowired
	ModelMapper mapper;
	public boolean userRegistration(UserInformationdto userInformationdto)
	{
		UserInformation userInformation=mapper.map(userInformationdto, UserInformation.class);
		UserInformation insertUserDetails =userInformationdao.insertuserDetails(userInformation);
		if(insertUserDetails!=null)
		{
			return true;
		}
		else
		{
			return false;
		}
	
	}
	public boolean userLogin(String emailid, String password)
	{
		return userInformationdao.selectUserDataByUsingEmailidAndPassword(emailid, password);
	}
}
