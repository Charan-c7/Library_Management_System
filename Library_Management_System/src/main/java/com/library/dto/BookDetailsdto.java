package com.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDetailsdto 
{
	private int bookid;
	@NotBlank(message = "Invalid Title")
	private String title;
	@NotBlank(message = "Invalid Author")	
	private String author;
	@NotBlank(message = "Invalid Genre")	
	private String genre;
	@NotBlank(message = "Invalid Language")	
	private String language;
	@Min(value = 10, message = "Invalid No Of pages")
	private int noofpages;
	@Min(value = 0,message = "Invalid Amount")
	private int price;
}
