package com.global_service.dto;

import com.global_service.external.CarDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderWithCarDto {
	private OrderResponseDto orderResponseDto;
	private CarDto carDto;
}
