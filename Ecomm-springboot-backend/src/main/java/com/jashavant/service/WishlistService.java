package com.jashavant.service;


import com.jashavant.exception.WishlistNotFoundException;
import com.jashavant.model.Product;
import com.jashavant.model.User;
import com.jashavant.model.Wishlist;

public interface WishlistService {

    Wishlist createWishlist(User user);

    Wishlist getWishlistByUserId(User user);

    Wishlist addProductToWishlist(User user, Product product) throws WishlistNotFoundException;

}

