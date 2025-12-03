package com.support.desk.dto;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class UserRegistrationDTO {

    private String username;

    private String fullName;

    private String email;


    private String password;

    private int age;

    private String gender;


    private String phoneNumber;

}
