package com.example.demo.controller;

import com.example.demo.dto.UserInfoDTO;
import com.example.demo.entity.Administrator;
import com.example.demo.entity.HealthInfo;
import com.example.demo.entity.User;
import com.example.demo.service.AdministratorService;
import com.example.demo.service.UserManagementService;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.HealthInfoRepository;
import jakarta.servlet.http.HttpSession; // Spring Boot 3.x
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 管理员登录、注册，以及对用户信息的增删改 查
 */
@RestController
@RequestMapping("/admin")
public class AdministratorController {

    @Autowired
    private AdministratorService administratorService;

    @Autowired
    private UserManagementService userManagementService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HealthInfoRepository healthInfoRepository;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Administrator admin, HttpSession session) {
        Integer sno = admin.getManageSno();
        Integer pwd = admin.getManagePassword();

        Administrator found = administratorService.login(sno, pwd);
        if (found != null) {
            session.setAttribute("admin", found);
            Map<String,Object> body = new HashMap<>();
            body.put("message", "登录成功");
            body.put("manageID", found.getManageID());
            body.put("manageSno", found.getManageSno());
            return ResponseEntity.ok(body);
        } else {
            Map<String,Object> body = new HashMap<>();
            body.put("message", "账号或密码错误");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Administrator admin) {
        boolean ok = administratorService.register(admin);
        Map<String,Object> body = new HashMap<>();
        if (ok) {
            body.put("message", "注册成功");
            return ResponseEntity.ok(body);
        } else {
            body.put("message", "账号已存在");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserInfoDTO>> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserInfoDTO> result = new ArrayList<>();

        for (User user : users) {
            String email = user.getEmail();
            String sex = user.getSex();
            String eat = user.getEat();

            Float height = null, weight = null, bmi = null;
            Optional<HealthInfo> hiOpt = Optional.ofNullable(healthInfoRepository.findByUser(user));
            if (hiOpt.isPresent()) {
                HealthInfo hi = hiOpt.get();
                height = hi.getHeight();
                weight = hi.getWeight();
                bmi = hi.getBmi();
            }
            result.add(new UserInfoDTO(email, sex, height, weight, bmi, eat));
        }
        return ResponseEntity.ok(result);
    }

    @PutMapping("/user")
    public ResponseEntity<Map<String,Object>> updateUser(@RequestBody UserInfoDTO dto) {
        String email = dto.getEmail();
        Optional<User> userOpt = userRepository.findById(email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "用户不存在"));
        }
        User user = userOpt.get();
        user.setSex(dto.getSex());
        user.setEat(dto.getEat());
        userRepository.save(user);

        Optional<HealthInfo> hiOpt = Optional.ofNullable(healthInfoRepository.findByUser(user));
        HealthInfo hi;
        if (hiOpt.isPresent()) {
            hi = hiOpt.get();
        } else {
            hi = new HealthInfo();
            hi.setUser(user);
        }
        hi.setHeight(dto.getHeight());
        hi.setWeight(dto.getWeight());
        if (dto.getHeight() != null && dto.getWeight() != null && dto.getHeight() > 0) {
            float hM = dto.getHeight() / 100f;
            float bmi = dto.getWeight() / (hM * hM);
            hi.setBmi(Math.round(bmi * 10f) / 10f);
        } else {
            hi.setBmi(null);
        }
        healthInfoRepository.save(hi);

        return ResponseEntity.ok(Map.of("message", "更新成功"));
    }

    @DeleteMapping("/user/{email}")
    public ResponseEntity<Map<String,Object>> deleteUser(@PathVariable String email) {
        // 调用 Service 层方法进行删除
        boolean deleted = userManagementService.deleteUserByEmail(email);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "用户不存在"));
        }
        return ResponseEntity.ok(Map.of("message", "删除成功"));
    }
}
