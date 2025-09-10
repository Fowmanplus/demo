package com.example.demo.service;

import com.example.demo.dto.HealthInfoDTO;
import com.example.demo.entity.HealthInfo;
import com.example.demo.entity.User;
import com.example.demo.mapper.HealthInfoMapper;
import com.example.demo.repository.HealthInfoRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HealthInfoServiceImpl implements HealthInfoService {

    @Autowired
    private HealthInfoMapper healthInfoMapper;

    @Override
    public Float getBmiByEmail(String email) {
        return healthInfoMapper.selectBmiByEmail(email);
    }

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HealthInfoRepository healthInfoRepository;

    @Transactional  // 确保方法执行在事务中
    public HealthInfo updateHealthInfo(String email, HealthInfoDTO healthInfoDTO) {
        // 查找用户
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("用户未找到");
        }

        // 更新用户信息
        user.setSex(healthInfoDTO.getSex());
        user.setAge(healthInfoDTO.getAge());
        user.setEat(healthInfoDTO.getEat());
        userRepository.save(user);

        // 查找健康信息
        HealthInfo healthInfo = healthInfoRepository.findByUser(user);
        if (healthInfo == null) {
            throw new RuntimeException("健康信息未找到");
        }

        // 更新健康信息
        healthInfo.setWeight(healthInfoDTO.getWeight());
        healthInfo.setHeight(healthInfoDTO.getHeight());
        return healthInfoRepository.save(healthInfo);  // 保存更新后的健康信息
    }
}

