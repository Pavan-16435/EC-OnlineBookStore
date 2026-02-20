package com.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.book.entity.BooksModule;
import com.book.entity.CartModule;
import com.book.entity.Customer;

public interface CartModuleRepo extends JpaRepository<CartModule, Long>{

	CartModule findByCustomerAndBooksModule(Customer customer, BooksModule booksModule);


}
