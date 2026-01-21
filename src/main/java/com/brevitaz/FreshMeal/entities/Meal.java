package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Meal {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;
    private String name ;
    private String items ;
    private String about ;
    private BigDecimal price ;
    private boolean active ;

    @ManyToOne(fetch = FetchType.LAZY)
    private FoodPartner foodPartner ;
}
