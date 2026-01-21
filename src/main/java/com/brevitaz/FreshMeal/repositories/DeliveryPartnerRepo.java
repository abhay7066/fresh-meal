package com.brevitaz.FreshMeal.repositories;

import com.brevitaz.FreshMeal.entities.DeliveryPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryPartnerRepo extends JpaRepository<DeliveryPartner , Long> {

}
