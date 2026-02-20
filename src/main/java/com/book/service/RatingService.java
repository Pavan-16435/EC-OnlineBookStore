package com.book.service;

import java.util.List;

import com.book.entity.Ratings;
import com.book.model.RatingsDto;

public interface RatingService {


	public Ratings createRatingRivews(RatingsDto ratingsDto);

	public List<Ratings> getByAllReview();

}
