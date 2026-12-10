package com.jashavant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jashavant.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {



}
