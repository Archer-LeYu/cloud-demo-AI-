package com.claude.order.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderCreateReq {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "订单项不能为空")
    private List<OrderItemDTO> items;

    private BigDecimal totalPrice;
}