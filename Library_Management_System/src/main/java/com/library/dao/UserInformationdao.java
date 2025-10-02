package com.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.UserInformation;
import com.library.repository.UserRepository;
/*It is the combination of @Component annotation
 * It is used to specify the class is used to perform 
 * database operations by depending up on repositories*/
@Repository
public class UserInformationdao 
{
	@Autowired
	UserRepository userRepository;
	
	public UserInformation insertuserDetails(UserInformation userInformation)
	{
		System.out.println(userRepository.getClass());
		return userRepository.save(userInformation);
	}
	public boolean selectUserDataByUsingEmailidAndPassword(String emailid, String password)
	{
		return userRepository.existsByEmailidAndPassword(emailid, password);
	}
}