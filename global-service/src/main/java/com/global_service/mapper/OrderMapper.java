package com.global_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.global_service.dto.OrderRequestDto;
import com.global_service.dto.OrderResponseDto;
import com.global_service.dto.OrderWithCarDto;
import com.global_service.external.CarDto;
import com.global_service.model.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
	@Mapping(target = "id", ignore = true)
	Order mapToEntity(OrderRequestDto orderRequestDto);
	OrderResponseDto mapToDto(Order order);
	OrderWithCarDto mapToOrderWithCar(OrderResponseDto orderResponseDto, CarDto carDto);
}
