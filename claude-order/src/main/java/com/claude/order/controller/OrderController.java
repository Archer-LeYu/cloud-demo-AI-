package com.claude.order.controller;

import com.claude.common.dto.R;
import com.claude.order.dto.OrderCreateReq;
import com.claude.order.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/order")
@Tag(name = "订单管理")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/list")
    @Operation(summary = "订单列表")
    public R list(@RequestParam(defaultValue = "1") int page,
                  @RequestParam(defaultValue = "10") int size) {
        return orderService.list(page, size);
    }

    @GetMapping("/{id}")
    @Operation(summary = "订单详情")
    public R getById(@PathVariable Long id) {
        return R.ok(orderService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建订单")
    public R create(@Valid @RequestBody OrderCreateReq req) {
        return R.ok(orderService.create(req));
    }

    @PostMapping("/{id}/pay")
    @Operation(summary = "支付订单")
    public R pay(@PathVariable Long id) {
        orderService.pay(id);
        return R.ok();
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "取消订单")
    public R cancel(@PathVariable Long id) {
        orderService.cancel(id);
        return R.ok();
    }
}