package com.claude.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.claude.order.domain.OrderDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<OrderDO> {
}