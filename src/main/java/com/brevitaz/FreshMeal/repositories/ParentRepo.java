package com.brevitaz.FreshMeal.repositories;

import com.brevitaz.FreshMeal.entities.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParentRepo extends JpaRepository<Parent, Long> {

}
