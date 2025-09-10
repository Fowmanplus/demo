package com.example.demo.service;

import com.example.demo.entity.Administrator;
import com.example.demo.mapper.AdministratorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 管理员相关业务逻辑
 */
@Service
public class AdministratorService {

    @Autowired
    private AdministratorMapper administratorMapper;

    /**
     * 登录：验证账号+密码是否匹配
     */
    public Administrator login(Integer manageSno, Integer managePassword) {
        return administratorMapper.login(manageSno, managePassword);
    }

    /**
     * 注册：先判断账号是否存在，不存在则插入并返回 true；否则返回 false
     */
    public boolean register(Administrator admin) {
        // 1. 检查账号是否已存在
        Administrator existing = administratorMapper.findBySno(admin.getManageSno());
        if (existing != null) {
            return false;
        }
        // 2. 不存在则插入
        int rows = administratorMapper.insert(admin);
        return rows == 1;
    }
}
