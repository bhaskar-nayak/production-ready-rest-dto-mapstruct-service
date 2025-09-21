package com.global_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.global_service.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
	
}
