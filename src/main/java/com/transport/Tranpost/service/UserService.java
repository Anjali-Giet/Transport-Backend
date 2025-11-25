package com.transport.Tranpost.service;

import com.transport.Tranpost.dto.UserDto;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static org.apache.logging.log4j.ThreadContext.isEmpty;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    EncryptionUtil encryptionUtil;

    public String createUser( String encryptedData)
    {

        UserDto userDto = encryptionUtil.decryptToObject(encryptedData, UserDto.class);
        String username = userDto.getUsername();
        String password = userDto.getPassword();

        if(!userRepo.getUserByUsername(username).isEmpty()){
            return encryptionUtil.base64Encode("User already exist");
        }

        String hashpassword = encryptionUtil.hashPassword(password);

        userRepo.insertUser(username,hashpassword);
        return encryptionUtil.base64Encode("User Created Successfully");
    }
}
