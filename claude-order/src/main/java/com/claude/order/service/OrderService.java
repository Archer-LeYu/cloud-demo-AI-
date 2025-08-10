package com.claude.order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.claude.common.dto.PageResp;
import com.claude.common.dto.R;
import com.claude.common.exception.BizException;
import com.claude.order.domain.OrderDO;
import com.claude.order.domain.OrderItemDO;
import com.claude.order.dto.OrderCreateReq;
import com.claude.order.dto.OrderDTO;
import com.claude.order.dto.OrderItemDTO;
import com.claude.order.feign.ProductFeignClient;
import com.claude.order.mapper.OrderItemMapper;
import com.claude.order.mapper.OrderMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService extends ServiceImpl<OrderMapper, OrderDO> {

    @Autowired
    private OrderItemMapper orderItemMapper;

    @Autowired
    private ProductFeignClient productFeignClient;

    public R<PageResp<OrderDTO>> list(int page, int size) {
        IPage<OrderDO> pageResult = this.page(new Page<>(page, size));
        return R.ok(PageResp.of(pageResult.getTotal(), pageResult.getPages(),
            pageResult.getRecords().stream().map(this::convertToDTO).collect(Collectors.toList())));
    }

    public OrderDTO getById(Long id) {
        OrderDO order = super.getById(id);
        if (order == null) {
            throw new BizException("订单不存在");
        }
        return convertToDTO(order);
    }

    @Transactional(rollbackFor = Exception.class)
    public Long create(OrderCreateReq req) {
        // 计算总价并扣减库存
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (OrderItemDTO item : req.getItems()) {
            // 远程调用扣减库存
            R result = productFeignClient.reduceStock(item.getProductId(), item.getQuantity());
            if (result.getCode() != 200) {
                throw new BizException("库存不足");
            }
            totalPrice = totalPrice.add(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        // 创建订单
        OrderDO order = new OrderDO();
        order.setUserId(req.getUserId());
        order.setTotalPrice(totalPrice);
        order.setStatus(0); // 待支付
        this.save(order);

        // 创建订单项
        for (OrderItemDTO item : req.getItems()) {
            OrderItemDO orderItem = new OrderItemDO();
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(item.getProductId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getPrice());
            orderItemMapper.insert(orderItem);
        }

        return order.getId();
    }

    public void pay(Long id) {
        OrderDO order = super.getById(id);
        if (order == null) {
            throw new BizException("订单不存在");
        }
        if (order.getStatus() != 0) {
            throw new BizException("订单状态异常");
        }
        order.setStatus(1); // 已支付
        this.updateById(order);
    }

    public void cancel(Long id) {
        OrderDO order = super.getById(id);
        if (order == null) {
            throw new BizException("订单不存在");
        }
        if (order.getStatus() != 0) {
            throw new BizException("订单状态异常");
        }
        order.setStatus(4); // 已取消
        this.updateById(order);
    }

    private OrderDTO convertToDTO(OrderDO order) {
        OrderDTO dto = new OrderDTO();
        BeanUtils.copyProperties(order, dto);
        
        // 查询订单项
        List<OrderItemDO> items = orderItemMapper.selectList(
            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<OrderItemDO>()
                .eq("order_id", order.getId()));
        
        List<OrderItemDTO> itemDTOs = items.stream().map(item -> {
            OrderItemDTO itemDTO = new OrderItemDTO();
            BeanUtils.copyProperties(item, itemDTO);
            return itemDTO;
        }).collect(Collectors.toList());
        
        dto.setItems(itemDTOs);
        return dto;
    }
}