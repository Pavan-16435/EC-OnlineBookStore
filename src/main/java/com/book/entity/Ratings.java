package com.book.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ratings") 
public class Ratings {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
	public Ratings() {
		super();
	}


	public Ratings(Long id, int rate, String reviewText, BooksModule booksModule, Customer customer,
			LocalDateTime createdDate, LocalDateTime updatedDate) {
		super();
		this.id = id;
		this.rate = rate;
		this.reviewText = reviewText;
		this.booksModule = booksModule;
		this.customer = customer;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public int getRate() {
		return rate;
	}


	public void setRate(int rate) {
		this.rate = rate;
	}


	public String getReviewText() {
		return reviewText;
	}


	public void setReviewText(String reviewText) {
		this.reviewText = reviewText;
	}


	public BooksModule getBooksModule() {
		return booksModule;
	}


	public void setBooksModule(BooksModule booksModule) {
		this.booksModule = booksModule;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}


	@Column(name = "rate")
	private int rate;
	
	@Column(name = "reviewText")
	private String reviewText;
	
	
	@ManyToOne
	@JoinColumn(name = "book_id" ,updatable = false)
	private BooksModule booksModule;
	
	@ManyToOne
	@JoinColumn(name = "custmer_id" ,updatable = false)
	private Customer customer;
	
	
	@CreationTimestamp
	@Column(name = "createdDate" ,updatable = false)
	public LocalDateTime createdDate;
	
	
	@UpdateTimestamp
	@Column(name = "updatedDate")
	public LocalDateTime updatedDate;
	

}
