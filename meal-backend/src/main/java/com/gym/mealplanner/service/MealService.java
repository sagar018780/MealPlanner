package com.gym.mealplanner.service;

import java.util.List;

import com.gym.mealplanner.model.Meal;

public interface MealService {
	public abstract Meal createMealInfo(Meal m);

	public abstract List<Meal> getAllMealInfo();

	public abstract Meal getMealbyId(Integer Id);

	public abstract void deleteMeal(Integer Id);

	public abstract Meal update(Meal m, Integer id);


}
