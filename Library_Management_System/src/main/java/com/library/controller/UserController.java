package com.library.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.library.dto.BookDetailsdto;
import com.library.dto.UserInformationdto;
import com.library.entity.BookDetails;
import com.library.service.BookService;
import com.library.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/user")
public class UserController
{

	@Autowired
	UserService userService;
	
	@Autowired
	BookService bookService;
	
	@RequestMapping("/userregistrationpage")
	public String userRegistrationPage()
	{
		return "UserRegistration";
	}
	
	
	@RequestMapping("/registration")
	public String userRegistration(@Valid UserInformationdto userInformationdto, Model model) 
	{
	    Boolean insertDetails = userService.userRegistration(userInformationdto);
	    if (insertDetails) 
	    {
	        model.addAttribute("successMessage", "Registration Successful!"); // For popup
	    } 
	    else 
	    {
	        model.addAttribute("errorMessage", "Registration Failed. Please try again.");
	    }
	    return "UserRegistration"; // Return the same page to show popup
	}
	@RequestMapping("/userloginpage")
	public String userLoginPage()
	{
		return "UserLogin";
	}
	@PostMapping("/login")
	public String userloginRequest(String emailid, String password,Model model)
	{
		if(userService.userLogin(emailid, password))
		{
			List<BookDetails> allBookDetails =bookService.getAllBookDetails();
			model.addAttribute("allbookdetails", allBookDetails);
			 return "UserBookDetails";
		}
		else
		{
			return "UserLogin";
		}
	}
	

}