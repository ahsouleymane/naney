package com.naney.service;

import java.util.List;

import com.naney.model.Car;

public interface CarService {
	
	public Car saveCar(Car car);
	
	public List<Car> getAllCar();

}
