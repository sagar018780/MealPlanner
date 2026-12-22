package com.gym.mealplanner.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gym.mealplanner.model.Meal;
import com.gym.mealplanner.repo.MealRepo;

@Service
public class MealServiceImpl implements MealService {
	@Autowired
	MealRepo mealRepo;

	@Override
	public Meal createMealInfo(Meal m) {
		return mealRepo.save(m);
	}

	@Override
	public List<Meal> getAllMealInfo() {
		return mealRepo.findAll();
	}

	@Override
	public Meal getMealbyId(Integer Id) {
		return mealRepo.findById(Id).get();
	}

	@Override
	public void deleteMeal(Integer Id) {
		mealRepo.deleteById(Id);
	}

	@Override
	public Meal update(Meal m, Integer id) {
		Meal dataFromDb = getMealbyId(id);
		dataFromDb.setCalories(m.getCalories());
		dataFromDb.setCrabsGrams(m.getCrabsGrams());
		dataFromDb.setFatsGrams(m.getFatsGrams());
		dataFromDb.setFitnessGoal(m.getFitnessGoal());
		dataFromDb.setMealName(m.getMealName());
		dataFromDb.setMealType(m.getMealType());
		dataFromDb.setPreDay(m.getPreDay());
		dataFromDb.setProteinGrams(m.getProteinGrams());
		return mealRepo.save(dataFromDb);
	}

}
