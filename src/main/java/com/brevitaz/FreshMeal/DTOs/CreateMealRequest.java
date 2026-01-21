package com.brevitaz.FreshMeal.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateMealRequest {

    private String name ;
    private String items ;
    private String about ;
    private BigDecimal price ;
    private Long createById ;
}
