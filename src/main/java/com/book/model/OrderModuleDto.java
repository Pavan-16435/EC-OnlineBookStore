package com.book.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class OrderModuleDto {
	
	public OrderModuleDto() {
		super();
	}
	public OrderModuleDto(Long custmerId, List<String> title) {
		super();
		this.custmerId = custmerId;
		this.title = title;
	}
	public Long getCustmerId() {
		return custmerId;
	}
	public void setCustmerId(Long custmerId) {
		this.custmerId = custmerId;
	}
	public List<String> getTitle() {
		return title;
	}
	public void setTitle(List<String> title) {
		this.title = title;
	}
	private Long custmerId;
	private List<String> title;
	
	
	

}
