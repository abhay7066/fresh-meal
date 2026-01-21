package com.brevitaz.FreshMeal.repositories;

import com.brevitaz.FreshMeal.entities.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MealRepo extends JpaRepository<Meal , Long> {
}
