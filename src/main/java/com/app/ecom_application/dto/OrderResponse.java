package com.app.ecom_application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.app.ecom_application.model.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {
	
	private Long id;
	private BigDecimal totalAmount;
	private OrderStatus status;
	private List<OrderItemDto> items;
	private LocalDateTime createdAt;
	
	
	

}
