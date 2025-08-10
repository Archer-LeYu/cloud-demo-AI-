package com.claude.product.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.claude.common.dto.PageResp;
import com.claude.common.dto.R;
import com.claude.common.exception.BizException;
import com.claude.product.domain.ProductDO;
import com.claude.product.dto.ProductCreateReq;
import com.claude.product.dto.ProductDTO;
import com.claude.product.dto.ProductUpdateReq;
import com.claude.product.mapper.ProductMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class ProductService extends ServiceImpl<ProductMapper, ProductDO> {

    public R<PageResp<ProductDTO>> list(int page, int size) {
        IPage<ProductDO> pageResult = this.page(new Page<>(page, size));
        return R.ok(PageResp.of(pageResult.getTotal(), pageResult.getPages(), 
            pageResult.getRecords().stream().map(this::convertToDTO).collect(Collectors.toList())));
    }

    public ProductDTO getById(Long id) {
        ProductDO product = super.getById(id);
        if (product == null) {
            throw new BizException("商品不存在");
        }
        return convertToDTO(product);
    }

    public Long create(ProductCreateReq req) {
        ProductDO product = new ProductDO();
        BeanUtils.copyProperties(req, product);
        this.save(product);
        return product.getId();
    }

    public void update(ProductUpdateReq req) {
        ProductDO product = super.getById(req.getId());
        if (product == null) {
            throw new BizException("商品不存在");
        }
        BeanUtils.copyProperties(req, product);
        this.updateById(product);
    }

    public void delete(Long id) {
        if (!super.removeById(id)) {
            throw new BizException("商品不存在");
        }
    }

    public void reduceStock(Long id, Integer quantity) {
        ProductDO product = super.getById(id);
        if (product == null) {
            throw new BizException("商品不存在");
        }
        if (product.getStock() < quantity) {
            throw new BizException("库存不足");
        }
        product.setStock(product.getStock() - quantity);
        this.updateById(product);
    }

    private ProductDTO convertToDTO(ProductDO product) {
        ProductDTO dto = new ProductDTO();
        BeanUtils.copyProperties(product, dto);
        return dto;
    }
}