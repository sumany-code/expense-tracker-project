package com.example.services;

import com.example.entity.Alert;
import com.example.entity.User;
import com.example.repository.AlertRepository;
import com.example.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class AlertService {
    private final AlertRepository alertRepository;
    private final UserRepository userRepository;
    public void createAndSend(Long userId,String message,String type){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));


        Alert a =Alert.builder().user(user).type(type).message(message).createdAt(LocalDateTime.now()).build();
        alertRepository.save(a);

    }
}
