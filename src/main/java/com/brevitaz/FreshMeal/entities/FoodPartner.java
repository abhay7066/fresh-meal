package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class FoodPartner {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    @Column(nullable = false)
    private String password ;

    @Column(nullable = false)
    private String name ;

    @Column(nullable = false , unique = true)
    @Size(min = 10 , max = 10)
    private String phon ;
    private String address ;
    private String city ;
    @Column(nullable = false)
    private String pincode ;

    private BigDecimal ratting ;

    @OneToMany(mappedBy = "foodPartner" , fetch = FetchType.LAZY)
    private List<Meal> mealList ;
}
