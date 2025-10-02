package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.library.dto.BookDetailsdto;
import com.library.entity.BookDetails;
import com.library.service.BookService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/book")
public class BookController 
{
	
	@Autowired
	BookService bookService;
	
	@RequestMapping("/bookdetailspage")
	public String addBookDetailspage()
	{
		return "BookDetails";
	}
	
	@RequestMapping("/displaybookdetailspage")
	public String displayBookDetails()
	{
		return "DisplayAllBookDetails";
	}
	
	@PostMapping("/bookdetails")
	public String addBookDetails(@Valid BookDetailsdto bookDetailsDTO,Model model)
	{
		System.out.println("ok");
		if(bookService.addBookDetails(bookDetailsDTO))
		{
			List<BookDetails> allBookDetails =bookService.getAllBookDetails();
			model.addAttribute("allbookdetails", allBookDetails);
			return "DisplayAllBookDetails";
		}
		else {
            model.addAttribute("errorMessage", "Book Data Not Inserted");
            return "BookDetails";
        }
	}

	@PostMapping("/user/filterbookdetails")
	public String filterBookDetails(String filterrequest,Model model)
	{
		List<BookDetails> list=bookService.findByTitleOrAuthorOrGenreOrLanguage(filterrequest);
		model.addAttribute("allbookdetails", list);
		return "UserBookDetails";
	}
	
	@PostMapping("/deletebook")
	public String deleteBook(Integer bookid, Model model) 
	{
	    if (bookService.deleteBook(bookid)) {
	        List<BookDetails> allBookDetails = bookService.getAllBookDetails();
	        model.addAttribute("allbookdetails", allBookDetails);
	        return "DisplayAllBookDetails"; 
	    } else {
	        model.addAttribute("errorMessage", "Failed to delete book");
	        return "DisplayAllBookDetails"; 
	    }
	}
	@RequestMapping("/editbook")
	public String editBookPage( Integer bookid, Model model) {
	    BookDetails book = bookService.getAllBookDetails()
	                                  .stream()
	                                  .filter(b -> b.getBookid() == (bookid))
	                                  .findFirst()
	                                  .orElse(null);
	    model.addAttribute("book", book);
	    return "EditBook";
	}
	
	@PostMapping("/updatebook")
	public String updateBook(BookDetailsdto bookDetailsdto, Model model) {
	    if(bookService.updateBookDetails(bookDetailsdto)) {
	        model.addAttribute("allbookdetails", bookService.getAllBookDetails());
	        return "DisplayAllBookDetails";  // Redirect to book table
	    } else {
	        model.addAttribute("error", "Failed to update book");
	        return "EditBook";  // Stay on edit page if failed
	    }
	}
	
	@RequestMapping("/displayallbookdetails")
	public String displayAllBooksAdmin(Model model) {
	    List<BookDetails> allBookDetails = bookService.getAllBookDetails();
	    model.addAttribute("allbookdetails", allBookDetails);
	    return "DisplayAllBookDetails";
	}

	// For User - UserBookDetails
	@RequestMapping("/user/displayallbookdetails")
	public String displayAllBooksUser(Model model) {
	    List<BookDetails> allBookDetails = bookService.getAllBookDetails();
	    model.addAttribute("allbookdetails", allBookDetails);
	    return "UserBookDetails";
	}

}
