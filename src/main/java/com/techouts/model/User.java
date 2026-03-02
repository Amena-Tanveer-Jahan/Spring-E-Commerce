package com.techouts.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;
    private String userName;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(unique = true, nullable = false)
    private long phnNumber;
    @Column(length = 600)
    private String address;
    private String password;

    @OneToOne(mappedBy = "users", cascade = CascadeType.ALL)
    private Cart cart;
    @OneToMany(mappedBy = "users", cascade = CascadeType.ALL)
    private List<Orders> orders = new ArrayList<>();
}
