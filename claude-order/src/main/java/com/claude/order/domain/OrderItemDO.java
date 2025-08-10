package com.claude.order.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.claude.common.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("order_item")
public class OrderItemDO extends BaseEntity {

    private Long orderId;

    private Long productId;

    private Integer quantity;

    private BigDecimal price; // 商品单价
}