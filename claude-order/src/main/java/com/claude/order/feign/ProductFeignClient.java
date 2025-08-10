package com.claude.order.feign;

import com.claude.common.dto.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "claude-product")
public interface ProductFeignClient {

    @PostMapping("/product/reduceStock")
    R reduceStock(@RequestParam("id") Long id, @RequestParam("quantity") Integer quantity);
}