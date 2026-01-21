package com.brevitaz.FreshMeal.authentication.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchoolRegistrationRequest {

    private String name ;
    private String address ;
    private String city ;
    private String pincode ;
}
