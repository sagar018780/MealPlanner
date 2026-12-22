package com.gym.mealplanner.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "mealplanner")
public class Meal {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;

	String mealName;
	String mealType;
	String fitnessGoal;
	Integer calories;
	Double proteinGrams;
	Double crabsGrams;
	Double fatsGrams;
	String preDay;
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMealName() {
		return mealName;
	}

	public void setMealName(String mealName) {
		this.mealName = mealName;
	}

	public String getMealType() {
		return mealType;
	}

	public void setMealType(String mealType) {
		this.mealType = mealType;
	}

	public String getFitnessGoal() {
		return fitnessGoal;
	}

	public void setFitnessGoal(String fitnessGoal) {
		this.fitnessGoal = fitnessGoal;
	}

	public Integer getCalories() {
		return calories;
	}

	public void setCalories(Integer calories) {
		this.calories = calories;
	}

	public Double getProteinGrams() {
		return proteinGrams;
	}

	public void setProteinGrams(Double proteinGrams) {
		this.proteinGrams = proteinGrams;
	}

	public Double getCrabsGrams() {
		return crabsGrams;
	}

	public void setCrabsGrams(Double crabsGrams) {
		this.crabsGrams = crabsGrams;
	}

	public Double getFatsGrams() {
		return fatsGrams;
	}

	public void setFatsGrams(Double fatsGrams) {
		this.fatsGrams = fatsGrams;
	}

	public String getPreDay() {
		return preDay;
	}

	public void setPreDay(String preDay) {
		this.preDay = preDay;
	}

}
