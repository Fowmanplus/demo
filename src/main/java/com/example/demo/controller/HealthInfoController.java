package com.example.demo.controller;

import com.example.demo.service.HealthInfoService;
import com.example.demo.entity.HealthInfo;
import com.example.demo.repository.HealthInfoRepository;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.HealthInfoDTO;
import com.example.demo.service.HealthInfoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Optional;
import java.util.Map;
@RestController
@RequestMapping("/healthinfo")
public class HealthInfoController {

    @Autowired
    private HealthInfoRepository healthInfoRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private HealthInfoService healthInfoService;
    @Autowired
    private HealthInfoServiceImpl healthInfoServiceimpl;

    // 获取已登录用户的健康信息
    @GetMapping("/search/{email}")
    public HealthInfoDTO getHealthInfo(@PathVariable String email) {
        // 查询用户健康信息
        Optional<HealthInfo> healthInfoOpt = healthInfoRepository.findByEmail(email);
        // 查询用户基本信息（性别、年龄、饮食类型）
        Optional<User> userOpt = userRepository.findById(email);

        if (healthInfoOpt.isPresent() && userOpt.isPresent()) {
            HealthInfo healthInfo = healthInfoOpt.get();
            User user = userOpt.get();
            // 返回DTO对象
            return new HealthInfoDTO(
                    healthInfo.getHealthID(),
                    healthInfo.getWeight(),
                    healthInfo.getHeight(),
                    user.getSex(),
                    user.getAge(),
                    user.getEat()
            );
        } else {
            throw new RuntimeException("未找到该用户的健康信息");
        }
    }

    // 更新健康信息
    @PutMapping("/update")
    public ResponseEntity<Map<String, Object>> updateHealthInfo(@RequestBody HealthInfoDTO healthInfoDTO) {
        Map<String, Object> response = new HashMap<>();
        try {
            System.out.println("Received request to update health info for email: " + healthInfoDTO.getEmail());  // 打印日志

            // 调用 Service 层更新健康信息
            HealthInfo updatedHealthInfo = healthInfoServiceimpl.updateHealthInfo(healthInfoDTO.getEmail(), healthInfoDTO);

            // 检查返回的 updatedHealthInfo 是否为空
            if (updatedHealthInfo == null) {
                response.put("message", "No health info found for the provided email");
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }

            // 构造成功返回的 Map
            response.put("status", "success");
            response.put("healthInfo", updatedHealthInfo);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();  // 打印详细的异常信息
            response.put("message", "更新健康信息失败");
            response.put("error", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
