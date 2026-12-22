package com.gym.mealplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.mealplanner.model.Meal;
import com.gym.mealplanner.service.MealService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/meal")

public class MealController {
	@Autowired
	MealService mealService;

	@PostMapping
	Meal createMealInfo(@RequestBody Meal m) {
		return mealService.createMealInfo(m);
	}

	@GetMapping("/getAll")
	List<Meal> getMealinfo() {
		return mealService.getAllMealInfo();

	}

	@GetMapping("/get/{id}")
	Meal getMealinfo(@PathVariable("id") Integer id) {
		return mealService.getMealbyId(id);

	}

	@DeleteMapping("/{id}")
	String deleteMealData(@PathVariable("id") Integer id) {
		mealService.deleteMeal(id);
		return +id + " Successfully deleted";
	}

	@PutMapping("/{id}")
	Meal updateMealData(@RequestBody Meal m, @PathVariable("id") Integer id) {
		return mealService.update(m, id);

	}
}
