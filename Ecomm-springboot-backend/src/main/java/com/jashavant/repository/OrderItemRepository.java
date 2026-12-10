package com.jashavant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jashavant.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
