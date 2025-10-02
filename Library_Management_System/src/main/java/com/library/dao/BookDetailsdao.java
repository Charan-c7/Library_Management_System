package com.library.dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.BookDetails;
import com.library.repository.BookRepository;

@Repository
public class BookDetailsdao 
{

	@Autowired
	BookRepository bookRepository;
	
	public BookDetails insertBookDetails(BookDetails bookDetails)
	{
		System.out.println(bookRepository.getClass());
		return bookRepository.save(bookDetails);
	}
	public  List<BookDetails> findAllBookDetails()
	{
		return bookRepository.findAll();
	}
	public void deleteBookById(Integer bookid) 
	{
	    bookRepository.deleteById(bookid);
	}
	
	public List<BookDetails> findByTitleOrAuthorOrGenreOrLanguage(String filterrequest)
	{
		return	bookRepository.findByTitleOrAuthorOrGenreOrLanguage(filterrequest);
	}
	public BookDetails updateBookDetails(BookDetails bookDetails) 
	{
	    if (bookRepository.existsById(bookDetails.getBookid())) 
	    {
	        return bookRepository.save(bookDetails);  // save() will update if ID exists
	    }
	    else 
	    {
	        throw new RuntimeException("Book with id " + bookDetails.getBookid() + " not found");
	    }
	}
}
