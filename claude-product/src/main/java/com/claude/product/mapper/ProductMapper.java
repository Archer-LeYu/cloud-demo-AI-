package com.claude.product.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.claude.product.domain.ProductDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper extends BaseMapper<ProductDO> {
}