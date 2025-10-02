package com.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.library.entity.BookDetails;

public interface BookRepository extends JpaRepository<BookDetails, Integer>
{
	@Query("select book from BookDetails book where book.title=?1 or book.author=?1 or book.genre=?1 or book.language=?1")
	List<BookDetails>	findByTitleOrAuthorOrGenreOrLanguage(String filterrequest);
}
