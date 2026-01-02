package com.naney.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.naney.model.Driver;
import com.naney.repository.DriverRepository;
import com.naney.service.DriverService;

@Service
public class DriverServiceImpl implements DriverService {
	
	@Autowired
	private DriverRepository driverRepository;

	@Override
	public Driver saveDriver(Driver driver) {
		return driverRepository.save(driver);
	}

	@Override
	public List<Driver> getAllDriver() {
		return driverRepository.findAll();
	}

}
