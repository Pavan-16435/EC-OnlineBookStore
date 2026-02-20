package com.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.book.entity.BooksModule;

public interface BooksModuleRepo extends JpaRepository<BooksModule, Long>{

}
