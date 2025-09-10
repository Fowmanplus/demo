package com.example.demo.service;

import com.example.demo.entity.HealthInfo;
import com.example.demo.entity.User;
import com.example.demo.repository.HealthInfoRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserManagementService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HealthInfoRepository healthInfoRepository;

    /**
     * 删除一个用户以及该用户对应的健康信息。
     * 先查到 HealthInfo，再 delete(healthInfo)，最后 delete(user)。
     */
    @Transactional
    public boolean deleteUserByEmail(String email) {
        // 1. 查找用户
        Optional<User> userOpt = userRepository.findById(email);
        if (userOpt.isEmpty()) {
            return false; // 用户不存在
        }
        User user = userOpt.get();

        // 2. 查找对应的 HealthInfo
        Optional<HealthInfo> hiOpt = Optional.ofNullable(healthInfoRepository.findByUser(user));
        hiOpt.ifPresent(healthInfoRepository::delete); // 如果存在就删除

        // 3. 删除 User 本身
        userRepository.delete(user);

        return true;
    }
}
