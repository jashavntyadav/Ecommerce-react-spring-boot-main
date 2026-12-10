package com.jashavant.repository;

import com.jashavant.model.Cart;
import com.jashavant.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jashavant.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {


    CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);


}
