package com.claude.product.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class ProductUpdateReq {

    @NotNull(message = "商品ID不能为空")
    private Long id;

    private String name;

    private BigDecimal price;

    private Integer stock;
}