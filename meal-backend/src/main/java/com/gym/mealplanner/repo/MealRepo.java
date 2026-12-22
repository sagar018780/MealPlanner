package com.gym.mealplanner.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.mealplanner.model.Meal;

@Repository
public interface MealRepo extends JpaRepository<Meal, Integer> {

}
