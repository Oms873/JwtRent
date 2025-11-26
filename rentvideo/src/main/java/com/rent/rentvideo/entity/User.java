package com.rent.rentvideo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {
       @Id
       @GeneratedValue(strategy = GenerationType.AUTO)
       private Long id;
       private String firstname;
       private String lastname;
       private String email;
       private String password;
       private Role role = Role.CUSTOMER;
}
