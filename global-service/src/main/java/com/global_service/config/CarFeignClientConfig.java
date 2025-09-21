package com.global_service.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.global_service.external.CarDto;
import com.global_service.util.ApiResponse;


@FeignClient(name="PRODUCTION", path = "/api/cars")
public interface CarFeignClientConfig {
	@GetMapping("/{id}")
	ApiResponse<CarDto> getCarById(@PathVariable("id") Long id);
}
