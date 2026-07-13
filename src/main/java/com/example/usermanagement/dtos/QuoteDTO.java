package com.example.usermanagement.dtos;

import lombok.Getter;
import lombok.Setter;


public class QuoteDTO {
	
	private Integer id;
	
	private String quote;
	
	private String author;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getQuote() {
		return quote;
	}

	public void setQuote(String quote) {
		this.quote = quote;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}
	
	
	

}
