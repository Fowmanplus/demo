package com.example.demo.controller;

import com.example.demo.service.UserService;
import com.example.demo.entity.HealthInfo;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.HealthInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;


@RestController
//@RequestMapping("/api")
public class UserController {
    @Autowired
    private final UserService userService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private HealthInfoRepository healthInfoRepository; // 注入 HealthInfoRepository

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody User user) {
        String email = user.getEmail();
        String password = user.getPassword();
        User token = userMapper.findPerson(email,password);
        if (token != null) {
            Map<String, String> response = new HashMap<>();
            response.put("token", user.getEmail());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "邮箱或密码错误");
            return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody User user) {
        String email = user.getEmail();
        User existingUser = userMapper.findByEmail(email);

        if (existingUser == null) {
            // 保存用户信息到 user 表
            userService.save(user);

            // 创建并保存健康信息
            HealthInfo healthInfo = new HealthInfo();
            healthInfo.setUser(user); // 设置用户对象
            healthInfo.setWeight(65.0f); // 默认值
            healthInfo.setHeight(170.0f); // 默认值
            healthInfoRepository.save(healthInfo); // 保存健康信息

            Map<String, String> response = new HashMap<>();
            response.put("token", user.getEmail());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "邮箱已被注册");
            return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
        }
    }

}
