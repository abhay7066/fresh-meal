package com.brevitaz.FreshMeal.controllers;

import com.brevitaz.FreshMeal.DTOs.GetAllMealResponse;
import com.brevitaz.FreshMeal.entities.Meal;
import com.brevitaz.FreshMeal.services.ParentService;
import com.brevitaz.FreshMeal.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/parent")
public class ParentController {

    private final ParentService parentService ;

    public ParentController(ParentService parentService) {
        this.parentService = parentService;
    }

    @GetMapping("/allMeal")
    public ResponseEntity<ApiResponse<List<GetAllMealResponse>>> getAllMeal()
    {
        List<GetAllMealResponse> meals = parentService.getAllMean();

        return ResponseEntity.ok(ApiResponse.success(meals));
    }
}
