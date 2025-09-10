package com.example.demo.service;

import com.example.demo.entity.HealthInfo;
import com.example.demo.entity.User;
import com.example.demo.repository.HealthInfoRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.HealthInfoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public interface HealthInfoService {
    Float getBmiByEmail(String email);
}
