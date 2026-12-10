package com.jashavant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jashavant.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

	 Cart findByUserId(Long userId);
}
