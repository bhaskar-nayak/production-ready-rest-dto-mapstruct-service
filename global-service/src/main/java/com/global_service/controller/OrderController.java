package com.global_service.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.global_service.dto.OrderRequestDto;
import com.global_service.dto.OrderResponseDto;
import com.global_service.dto.OrderWithCarDto;
import com.global_service.service.OrderService;
import com.global_service.util.ApiResponse;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000/")
@AllArgsConstructor
public class OrderController {
	
	private OrderService orderService;
	
	@PostMapping("addOrder")
	public ResponseEntity<ApiResponse<OrderResponseDto>> createOrders(@Valid @RequestBody OrderRequestDto orderRequestDto){
		OrderResponseDto orderResponse =orderService.createOrder(orderRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(201, "order created", LocalDateTime.now(), orderResponse));
	}
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<OrderWithCarDto>>> listAllOrders(){
		return ResponseEntity.ok(new ApiResponse<>(200, "success", LocalDateTime.now(), orderService.listOrders()));
	}
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderResponseDto>> findOrderById(@PathVariable Long id){
		return ResponseEntity.ok(new ApiResponse<>(200, "success", LocalDateTime.now(), orderService.getOrderById(id)));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderResponseDto>> updateOrder(@PathVariable Long id, @Valid @RequestBody OrderRequestDto orderRequestDto){
		return ResponseEntity.ok(new ApiResponse<>(200, "order updated success", LocalDateTime.now(), orderService.updateOrder(id, orderRequestDto)));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderResponseDto>> deleteOrder(@PathVariable Long id){
		orderService.deleteOrder(id);
		return ResponseEntity.ok(new ApiResponse<>(200, "order deleted success", LocalDateTime.now(), null));
	}
}
