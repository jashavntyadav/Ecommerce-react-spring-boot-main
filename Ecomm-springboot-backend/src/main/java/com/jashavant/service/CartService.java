package com.jashavant.service;

import com.jashavant.exception.ProductException;
import com.jashavant.model.Cart;
import com.jashavant.model.CartItem;
import com.jashavant.model.Product;
import com.jashavant.model.User;

public interface CartService {
	
	public CartItem addCartItem(User user,
								Product product,
								String size,
								int quantity) throws ProductException;
	
	public Cart findUserCart(User user);

}
