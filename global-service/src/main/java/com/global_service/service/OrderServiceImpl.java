package com.global_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.global_service.config.CarFeignClientConfig;
import com.global_service.dto.OrderRequestDto;
import com.global_service.dto.OrderResponseDto;
import com.global_service.dto.OrderWithCarDto;
import com.global_service.exceptions.ResourceNotFoundException;
import com.global_service.external.CarDto;
import com.global_service.mapper.OrderMapper;
import com.global_service.model.Order;
import com.global_service.repo.OrderRepository;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{
	
	    private final OrderRepository orderRepository;
	    private final OrderMapper orderMapper;
	    private final CarFeignClientConfig carFeignClientConfig;
	
	@Override
	public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
		Order order = orderMapper.mapToEntity(orderRequestDto);
		System.out.println("Saving Order: " + order);
		return orderMapper.mapToDto(orderRepository.save(order));
	}
	@Override
	public List<OrderWithCarDto> listOrders() {
//	    List<Order> orders = orderRepository.findAll();
//	    List<OrderWithCarDto> result = new ArrayList<>();
//
//	    for (Order order : orders) {
//	        OrderResponseDto responseDto = orderMapper.mapToDto(order);
//	        CarDto car = null;
//
//	        try {
//	            car = carFeignClientConfig.getCarById(order.getCarId()).getData();
//	        } catch (Exception ex) {
//	            System.out.println("Error fetching car: " + ex.getMessage());
//	        }
//
//	        result.add(new OrderWithCarDto(responseDto, car));
//	    }
//
//	    return result;
		
		return orderRepository.findAll()
	            .stream()
	            .map(this::convertToOrderWithCar)
	            .collect(Collectors.toList());
	}
//	It's not a problem. My method returns a List<OrderWithCarDto>, and the helper method just converts one Order to one OrderWithCarDto.
//	Then I use a stream to apply that conversion to every order and collect them into a list.
//	This is not related to raw types — I'm using proper generic types like List<OrderWithCarDto>, so everything is type-safe."
	private OrderWithCarDto convertToOrderWithCar(Order order) {
		OrderResponseDto orderResponse = orderMapper.mapToDto(order);
		 CarDto carDto = null;

		    try {
		        carDto = carFeignClientConfig.getCarById(order.getCarId()).getData();
		    } catch (Exception ex) {
		        System.out.println("Error fetching car: " + ex.getMessage());
		    }

		    return new OrderWithCarDto(orderResponse, carDto);
	}

	@Override
	public OrderResponseDto getOrderById(Long id) {
		Order orderId = orderRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("order is not found with id:" +id));
		return orderMapper.mapToDto(orderId);
	}

	@Override
	public OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto) {
		Order order = orderRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("order is not found with id:" +id));
		order.setCustomerName(orderRequestDto.getCustomerName());
		order.setOrderDate(orderRequestDto.getOrderDate());
		order.setTotalAmount(orderRequestDto.getTotalAmount());
		order.setStatus(orderRequestDto.getStatus());
		return orderMapper.mapToDto(orderRepository.save(order));
		
	}

	@Override
	public void deleteOrder(Long id) {
	Order order = orderRepository.findById(id)
			.orElseThrow(()-> new ResourceNotFoundException("order is not found with id:" + id));
			orderRepository.delete(order);
	}

}
