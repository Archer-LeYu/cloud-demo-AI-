package com.claude.product.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.claude.common.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("product")
public class ProductDO extends BaseEntity {

    private String name;

    private BigDecimal price;

    private Integer stock;
}