package com.brevitaz.FreshMeal.repositories;

import com.brevitaz.FreshMeal.entities.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolRepo extends JpaRepository<School, Long> {
}
