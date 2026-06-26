package com.dormitory.controller;

import com.dormitory.Json.RestBean;
import com.dormitory.entity.User;
import com.dormitory.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

/**
 * 个人信息控制器（个人主页直接从数据库读取）
 */
@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    /**
     * 获取当前登录用户的个人信息（从JWT解析后的登录态获取 username）
     * 前端调用：GET http://localhost:8080/api/user/profile
     * 请求头：Authorization: Bearer <token>
     */
    @GetMapping("/profile")
    public RestBean<?> getProfile(Principal principal) {
        if (principal == null) {
            return RestBean.failure(401, "未登录");
        }
        String username = principal.getName();
        User user = profileService.getProfileByUsername(username);
        // 避免把密码返回给前端
        user.setPassword(null);
        return RestBean.success(user);
    }
}

