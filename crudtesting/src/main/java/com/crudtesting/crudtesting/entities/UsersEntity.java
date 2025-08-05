package com.crudtesting.crudtesting.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name="users")
public class UsersEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    @Column(name="email",nullable=false,unique=true)
    private String email;

    @Column(name="password",nullable=false)
    private String password;

    @Column(name="date_of_birth")
    private String dateOfBirth;

    @Column(name="team",nullable = false)
    private String team;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "user-status",nullable = false)
    private Boolean userStatus=true;


}
