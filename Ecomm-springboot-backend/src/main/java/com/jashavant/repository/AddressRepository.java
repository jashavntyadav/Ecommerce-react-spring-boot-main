package com.jashavant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jashavant.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
