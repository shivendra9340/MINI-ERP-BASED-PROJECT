package com.shivendra.mini_erp_backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "owner")
public class Owner {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;

}
