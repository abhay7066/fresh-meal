package com.brevitaz.FreshMeal.authentication.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodPartnerRegisterRequest {

    private String name ;
    private String phone ;
    private String address ;
    private String city ;
    private String pincode ;
    private String password ;
}
