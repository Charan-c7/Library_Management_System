package com.library.service;


import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.BookDetailsdao;
import com.library.dto.BookDetailsdto;
import com.library.entity.BookDetails;

@Service
public class BookService 
{
	@Autowired
	BookDetailsdao bookDetailsdao;
	@Autowired
	ModelMapper mapper;
	public boolean addBookDetails(BookDetailsdto bookDetailsdto)
	{
		BookDetails bookDetails=mapper.map(bookDetailsdto, BookDetails.class);
		BookDetails addedBooks=bookDetailsdao.insertBookDetails(bookDetails);
		if(addedBooks!=null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	public List<BookDetails> getAllBookDetails()
	{
		return bookDetailsdao.findAllBookDetails();
	}
	
	public List<BookDetails> findByTitleOrAuthorOrGenreOrLanguage(String filterrequest)
	{
		return bookDetailsdao.findByTitleOrAuthorOrGenreOrLanguage(filterrequest);
	}
	public boolean deleteBook(Integer bookid) {
	    try {
	        bookDetailsdao.deleteBookById(bookid);
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
	public boolean updateBookDetails(BookDetailsdto bookDetailsdto) 
	{
	    BookDetails bookDetails = mapper.map(bookDetailsdto, BookDetails.class);
	    try 
	    {
	        bookDetailsdao.updateBookDetails(bookDetails);
	        return true;
	    }
	    catch (Exception e) 
	    {
	        return false;
	    }
	}
}
