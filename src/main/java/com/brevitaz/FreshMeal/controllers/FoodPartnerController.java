package com.brevitaz.FreshMeal.controllers;

import com.brevitaz.FreshMeal.DTOs.CreateMealRequest;
import com.brevitaz.FreshMeal.authentication.dtos.GeneralRegisterResponse;
import com.brevitaz.FreshMeal.services.FoodPartnerService;
import com.brevitaz.FreshMeal.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foodpartner")
public class FoodPartnerController {

    private final FoodPartnerService foodPartnerService ;

    public FoodPartnerController(FoodPartnerService foodPartnerService)
    {
        this.foodPartnerService = foodPartnerService;
    }


    @PostMapping("/createMeal")
    public ResponseEntity<ApiResponse<GeneralRegisterResponse>> createMeal(@RequestBody CreateMealRequest createMealRequest) {

        GeneralRegisterResponse fmgr = foodPartnerService.createNewMeal(createMealRequest) ;

        return ResponseEntity.ok(ApiResponse.success("Meal Created", fmgr)) ;
    }
}
