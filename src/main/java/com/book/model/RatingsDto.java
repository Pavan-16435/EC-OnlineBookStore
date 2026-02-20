package com.book.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RatingsDto {
	
	public RatingsDto() {
		super();
	}
	public RatingsDto(Long cusmerId, Long bookId, int rate, String reviewText) {
		super();
		this.cusmerId = cusmerId;
		this.bookId = bookId;
		this.rate = rate;
		this.reviewText = reviewText;
	}
	public Long getCusmerId() {
		return cusmerId;
	}
	public void setCusmerId(Long cusmerId) {
		this.cusmerId = cusmerId;
	}
	public Long getBookId() {
		return bookId;
	}
	public void setBookId(Long bookId) {
		this.bookId = bookId;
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
	private Long cusmerId;
	private Long bookId;
	private int rate;
	private String reviewText;
	
	

}
