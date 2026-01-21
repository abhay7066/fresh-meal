package com.brevitaz.FreshMeal.authentication.dtos;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ParentRegisterRequest {

    @NotNull(message = "Name must be needed")
    private String name ;

    @NotNull
    @Size(min = 10 , max = 10)
    private String phone ;

    @Email
    private String email ;

    private String address ;

    @NotNull
    private String city ;

    @NotNull
    @Size(min = 6, max = 6)
    private String pincode ;

    @NotNull
    private String relationType ;

    @NotNull
    @Size(min = 3)
    private String password ;

}
