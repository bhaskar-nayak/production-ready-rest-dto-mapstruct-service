package com.global_service.dto;

import java.time.LocalDate;
import com.global_service.model.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
    private Long id;
    private String customerName;
    private LocalDate orderDate;
    private double totalAmount;
    private OrderStatus status;
    private Long carId; 
}
