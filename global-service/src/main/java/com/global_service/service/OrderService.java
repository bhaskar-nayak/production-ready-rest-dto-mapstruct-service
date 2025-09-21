package com.global_service.service;

import java.util.List;

import com.global_service.dto.OrderRequestDto;
import com.global_service.dto.OrderResponseDto;
import com.global_service.dto.OrderWithCarDto;

public interface OrderService {
	OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
	List<OrderWithCarDto> listOrders();
	OrderResponseDto getOrderById(Long id);
	OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto);
	void deleteOrder(Long id);
}
