package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class DeliveryPartner {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    private String name ;
    @Column(nullable = false , unique = true)
    @Size(min = 10 , max = 10)
    private String phon ;

    @Column(nullable = false)
    private String password ;

    private String email ;

    private String vehicleType ;

    private boolean active ;
    private BigDecimal ratting ;
}
