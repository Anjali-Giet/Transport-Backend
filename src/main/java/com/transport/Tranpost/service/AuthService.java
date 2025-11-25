package com.transport.Tranpost.service;

import com.transport.Tranpost.dto.UserDto;
import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.util.EncryptionUtil;
import com.transport.Tranpost.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {
    @Autowired
    UserRepo userRepo;

    @Autowired
    EncryptionUtil encryptionUtil;

    @Autowired
    JwtUtil jwtUtil;

    public String login(String enctyptedData)
    {

        UserDto userDto = encryptionUtil.decryptToObject(enctyptedData,UserDto.class);

        String username = userDto.getUsername();
        String password = userDto.getPassword();

        List<UsersEntity> users = userRepo.getUserByUsername(username);
        if (users.isEmpty())
        {
            return encryptionUtil.base64Encode("Invalid username or password");
        }
        UsersEntity usersEntity = users.get(0);

        if(!encryptionUtil.checkPassword(password,usersEntity.getPassword()))
        {
            return encryptionUtil.base64Encode("Invalid username or Password");
        }

        String token = jwtUtil.generateToken(username);
        return encryptionUtil.base64Encode(token);
    }
}
