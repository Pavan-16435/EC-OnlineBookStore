package com.book.service;

import com.book.entity.CartModule;

public interface CartModuleService {

	public CartModule addToCart(Long custemerId, Long bookId, int quantity);

	public void deleteToCart(Long id);

}
