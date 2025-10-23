package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.io.Serializable;

@Entity
@Data
public class AppUser implements Serializable {
    @Id
    private Long id;
    private String name;
    private String email;
}