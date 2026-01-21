package com.brevitaz.FreshMeal.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetAllMealResponse {

    private String name ;
    private BigDecimal price ;
    private String about ;
    private String items ;
    private Long partnerId;

}
