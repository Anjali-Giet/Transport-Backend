package com.transport.Tranpost.repository;

import com.transport.Tranpost.entity.UsersEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserRepo  extends CrudRepository<UsersEntity, Long> {

    @Query(value = "select * from users where username = :username",nativeQuery = true)
    List<UsersEntity> getUserByUsername(@Param("username") String username);

    @Modifying
    @Transactional
    @Query(value = "insert into users(username,password) values(:username,:password)",nativeQuery = true)
    void insertUser(@Param("username") String username,@Param("password") String password);


}
