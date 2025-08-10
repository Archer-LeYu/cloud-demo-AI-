package com.claude.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.claude.order.domain.OrderItemDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItemDO> {
}