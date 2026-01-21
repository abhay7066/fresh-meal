package com.brevitaz.FreshMeal.services;

import com.brevitaz.FreshMeal.DTOs.CreateMealRequest;
import com.brevitaz.FreshMeal.authentication.dtos.GeneralRegisterResponse;
import com.brevitaz.FreshMeal.entities.FoodPartner;
import com.brevitaz.FreshMeal.entities.Meal;
import com.brevitaz.FreshMeal.repositories.FoodPartnerRepo;
import com.brevitaz.FreshMeal.repositories.MealRepo;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class FoodPartnerService {

    private final FoodPartnerRepo foodPartnerRepo;
    private final MealRepo mealRepo ;

    public FoodPartnerService(FoodPartnerRepo foodPartnerRepo, MealRepo mealRepo) {
        this.foodPartnerRepo = foodPartnerRepo;
        this.mealRepo = mealRepo;
    }

    public GeneralRegisterResponse createNewMeal(CreateMealRequest createMealRequest) {
        Meal meal = new Meal();
        meal.setName(createMealRequest.getName());
        meal.setItems(createMealRequest.getItems());
        meal.setAbout(createMealRequest.getAbout());
        meal.setPrice(createMealRequest.getPrice());

        FoodPartner fp = foodPartnerRepo.findById(createMealRequest.getCreateById())
                .orElseThrow(()-> new NoSuchElementException("there is not food partner with this id"));
        meal.setFoodPartner(fp);

        mealRepo.save(meal);


        return new GeneralRegisterResponse(meal.getName());
    }
}
