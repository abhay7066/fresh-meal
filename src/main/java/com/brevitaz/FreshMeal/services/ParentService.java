package com.brevitaz.FreshMeal.services;

import com.brevitaz.FreshMeal.DTOs.GetAllMealResponse;
import com.brevitaz.FreshMeal.entities.Meal;
import com.brevitaz.FreshMeal.repositories.MealRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParentService {
    private final MealRepo mealRepo ;

    public ParentService(MealRepo mealRepo) {
        this.mealRepo = mealRepo;
    }


    public List<GetAllMealResponse> getAllMean() {

        List<Meal> mealList = mealRepo.findAll();

        List<GetAllMealResponse> mealResponses = mealList.stream()
                .map(meal -> {
                    return GetAllMealResponse.builder()
                            .price(meal.getPrice())
                            .items(meal.getItems())
                            .about(meal.getAbout())
                            .partnerId(meal.getFoodPartner().getId())
                            .name(meal.getName())
                            .build() ;
                }).toList() ;

//        mealList.forEach((meal) ->
//                   mealResponses.add(new GetAllMealResponse(meal.getName(), meal.getPrice()  , meal.getAbout(),meal.getItems(),meal.getFoodPartner().getId()))
//        );

        return mealResponses;
    }
}
