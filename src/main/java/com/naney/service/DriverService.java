package com.naney.service;

import java.util.List;

import com.naney.model.Driver;

public interface DriverService {
	
	public Driver saveDriver(Driver driver);
	
	public List<Driver> getAllDriver();

}
