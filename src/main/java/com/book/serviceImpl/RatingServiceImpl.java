package com.book.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.entity.BooksModule;
import com.book.entity.Customer;
import com.book.entity.Ratings;
import com.book.exceptions.BookIdNotFoundException;
import com.book.exceptions.CustmerIDNotFoundException;
import com.book.model.RatingsDto;
import com.book.repository.BooksModuleRepo;
import com.book.repository.CustmerRepoo;
import com.book.repository.RatingsRepo;
import com.book.service.RatingService;

@Service
public class RatingServiceImpl implements RatingService{
	
	@Autowired 
	private  CustmerRepoo custmerRepoo;
	@Autowired 
	private BooksModuleRepo booksModuleRepo;
	@Autowired 
	private RatingsRepo ratingsRepo;

	@Override
	public Ratings createRatingRivews(RatingsDto ratingsDto) {
		
		 //  Step 1: Check if customer exists in DB using ID
	    // If not found, throw custom exception "Customer Id Not Found"
	    Customer customer = custmerRepoo.findById(ratingsDto.getCusmerId())
	        .orElseThrow(() -> new CustmerIDNotFoundException("Custmer Id Not found"));
	    
	    
	    //  Step 2: Check if book exists in DB using ID
	    // If not found, throw custom exception "Book Id not Found"
	    BooksModule booksModule = booksModuleRepo.findById(ratingsDto.getBookId())
	        .orElseThrow(() -> new BookIdNotFoundException("Book Id not Found"));
	    
	    Ratings rrr = new Ratings();
	    rrr.setBooksModule(booksModule);
	    rrr.setCustomer(customer);
	    rrr.setRate(ratingsDto.getRate());
	    rrr.setReviewText(ratingsDto.getReviewText());
	    ratingsRepo.save(rrr);
		return rrr;
	}

	@Override
	public List<Ratings> getByAllReview() {
		
		return ratingsRepo.findAll();
	}

}
