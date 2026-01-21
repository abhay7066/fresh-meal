package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@MappedSuperclass
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    private String name;
    @Column(nullable = false , unique = true)
    @Size(min = 10 , max = 10)
    private String phone;
    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    @Size(min = 3)
    private String password ;
    private String address ;
    private String city ;
    @Column(nullable = false)
    @Size(min = 6 , max = 6)
    private String pincode;

}
