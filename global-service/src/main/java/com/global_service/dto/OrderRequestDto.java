package com.global_service.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.global_service.model.OrderStatus;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderRequestDto {
		    
	    @NotBlank(message = "Customer name cannot be blank")
	    @Size(min = 2, max = 100, message = "Customer name must be between 2 and 100 characters")
	    private String customerName;
	    
	    @NotNull(message = "Order date is required")
	    @PastOrPresent(message = "Order date must be in the past or present")
	    @JsonFormat(pattern = "yyyy-MM-dd")
	    private LocalDate orderDate;

	    @NotNull(message = "Total amount is required")
	    @Min(value = 1, message = "Total amount must be greater than or equal to 1")
	    @Max(value = 10000, message = "Total amount cannot exceed 10,000")
	    private Double totalAmount;

	    @NotNull(message = "Order status is required")
	    private OrderStatus status;
	    @NotNull(message="car id must required")
	    private Long carId;
	}


