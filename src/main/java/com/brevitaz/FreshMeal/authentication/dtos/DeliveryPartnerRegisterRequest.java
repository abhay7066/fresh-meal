package com.brevitaz.FreshMeal.authentication.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPartnerRegisterRequest {

    private String name ;
    private String password ;
    private String email ;
    private String phone ;
    private String vehicleType ;

}
