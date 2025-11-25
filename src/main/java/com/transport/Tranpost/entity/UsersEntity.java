package com.transport.Tranpost.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class UsersEntity {

   @Id
   @GeneratedValue(strategy =GenerationType.IDENTITY)
    private  Long id;

    private String username;
    private String password;
}
