package com.brevitaz.FreshMeal.authentication.controllers;

import com.brevitaz.FreshMeal.authentication.dtos.*;
import com.brevitaz.FreshMeal.authentication.services.AuthService;
import com.brevitaz.FreshMeal.entities.DeliveryPartner;
import com.brevitaz.FreshMeal.util.ApiResponse;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService ;

    public AuthController(AuthService authService)
    {
        this.authService = authService ;
    }

    @PostMapping("/parent/")
    public ResponseEntity<ApiResponse<GeneralRegisterResponse>> createParent(@RequestBody ParentRegisterRequest parentRegisterRequest)
    {
        GeneralRegisterResponse pgr = authService.createNewParent(parentRegisterRequest);

        return ResponseEntity.ok(ApiResponse.success("Parent is created" , pgr ) );
    }

    @PostMapping("/school/")
    public ResponseEntity<ApiResponse<GeneralRegisterResponse>> createSchool(@RequestBody SchoolRegistrationRequest schoolRegistrationRequest){

        GeneralRegisterResponse sgr = authService.createNewSchool(schoolRegistrationRequest);

        return ResponseEntity.ok(ApiResponse.success("school is created" , sgr) ) ;
    }

    @PostMapping("/deliveryPartner/")
    public ResponseEntity<ApiResponse<GeneralRegisterResponse>> createDeliveryPartner (@RequestBody DeliveryPartnerRegisterRequest deliveryPartnerRegisterRequest){

        GeneralRegisterResponse dgr = authService.createNewDeliveryPartner(deliveryPartnerRegisterRequest);

        return ResponseEntity.ok(ApiResponse.success("Delivery Partner Created :" , dgr)) ;

    }

    @PostMapping("/foodPartner/")
    public ResponseEntity<ApiResponse<GeneralRegisterResponse>> createFoodPartner(@RequestBody FoodPartnerRegisterRequest foodPartnerRegisterRequest){

        GeneralRegisterResponse fgr = authService.createNewFoodPartner(foodPartnerRegisterRequest);

        return ResponseEntity.ok(ApiResponse.success("Food partner created" , fgr));
    }

}
