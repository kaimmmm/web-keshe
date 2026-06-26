package com.dormitory.service;

import com.dormitory.entity.User;
import com.dormitory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 个人信息服务（用于个人主页直接从数据库读取）
 */
@Service
public class ProfileService {

    @Autowired
    private UserRepository userRepository;

    /**
     * 根据用户名获取个人信息
     */
    public User getProfileByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
}

