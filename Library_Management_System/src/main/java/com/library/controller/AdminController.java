package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.library.entity.BookDetails;
import com.library.service.AdminService;
import com.library.service.BookService;

@Controller
@RequestMapping("/admin")
public class AdminController 
{
	@Autowired
    private AdminService adminService;

    @Autowired
    private BookService bookService;

   
    @RequestMapping("/adminloginpage")
    public String adminLoginPage() {
        return "AdminLogin";  // JSP/HTML for login form
    }
    
    @PostMapping("/adminlogin")
    public String adminLogin(String emailid, String password,Model model) {

        if (adminService.adminLogin(emailid, password)) {
            List<BookDetails> allBookDetails = bookService.getAllBookDetails();
            model.addAttribute("allbookdetails", allBookDetails);
            return "DisplayAllBookDetails"; 
        } else {
            model.addAttribute("error", "Invalid Admin Credentials");
            return "AdminLogin";
        }
    }
    @PostMapping("/user/filterbookdetails")
	public String filterBookDetails(String filterrequest,Model model)
	{
		List<BookDetails> list=bookService.findByTitleOrAuthorOrGenreOrLanguage(filterrequest);
		model.addAttribute("allbookdetails", list);
		return "DisplayAllBookDetails";
	}
}
