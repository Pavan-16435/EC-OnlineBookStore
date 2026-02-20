package com.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.book.entity.Customer;

@Repository  
public interface CustmerRepoo  extends JpaRepository<Customer, Long>{

}
