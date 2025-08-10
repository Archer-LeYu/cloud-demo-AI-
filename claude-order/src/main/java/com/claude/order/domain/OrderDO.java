package com.claude.order.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.claude.common.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("`order`")
public class OrderDO extends BaseEntity {

    private Long userId;

    private BigDecimal totalPrice;

    private Integer status; // 0:待支付 1:已支付 2:已发货 3:已完成 4:已取消
}