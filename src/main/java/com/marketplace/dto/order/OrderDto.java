package com.marketplace.dto.order;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class OrderDto {

    private Long id;

    private List<OrderItemDto> items;

    private double totalPrice;

    private String status;

    private LocalDateTime createdAt;
}
