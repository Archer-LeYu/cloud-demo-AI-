package com.claude.product.controller;

import com.claude.common.dto.R;
import com.claude.product.dto.ProductCreateReq;
import com.claude.product.dto.ProductUpdateReq;
import com.claude.product.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/product")
@Tag(name = "商品管理")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    @Operation(summary = "商品列表")
    public R list(@RequestParam(defaultValue = "1") int page,
                  @RequestParam(defaultValue = "10") int size) {
        return productService.list(page, size);
    }

    @GetMapping("/{id}")
    @Operation(summary = "商品详情")
    public R getById(@PathVariable Long id) {
        return R.ok(productService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建商品")
    public R create(@Valid @RequestBody ProductCreateReq req) {
        return R.ok(productService.create(req));
    }

    @PutMapping
    @Operation(summary = "更新商品")
    public R update(@Valid @RequestBody ProductUpdateReq req) {
        productService.update(req);
        return R.ok();
    }

/**
 * 删除商品的接口方法
 * 通过HTTP DELETE请求映射到指定路径
 *
 * @param id 要删除的商品ID，通过路径变量传递
 * @return 返回一个操作结果对象R，表示操作成功
 */
    @DeleteMapping("/{id}")    // 设置HTTP DELETE请求映射，路径中包含id变量
    @Operation(summary = "删除商品")    // 接口文档注解，描述接口功能为删除商品
    public R delete(@PathVariable Long id) {    // 方法定义，接收路径变量id
        productService.delete(id);    // 调用业务层的删除方法，传入id参数
        return R.ok();    // 返回操作成功的结果
    }

    @PostMapping("/reduceStock")
    @Operation(summary = "扣减库存")
    public R reduceStock(@RequestParam Long id, @RequestParam Integer quantity) {
        productService.reduceStock(id, quantity);
        return R.ok();
    }
}