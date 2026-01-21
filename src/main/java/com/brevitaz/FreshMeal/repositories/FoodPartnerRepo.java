package com.brevitaz.FreshMeal.repositories;

import com.brevitaz.FreshMeal.entities.FoodPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodPartnerRepo extends JpaRepository<FoodPartner , Long> {
}
