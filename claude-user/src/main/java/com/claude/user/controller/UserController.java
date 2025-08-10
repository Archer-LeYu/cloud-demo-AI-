package com.claude.user.controller;

import com.claude.common.dto.R;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Tag(name = "用户管理")
public class UserController {

    @GetMapping("/hello")
    @Operation(summary = "测试接口")
    public R<String> hello() {
        return R.ok("Hello from User Service!");
    }
}