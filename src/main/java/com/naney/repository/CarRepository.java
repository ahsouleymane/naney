package com.naney.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naney.model.Car;

public interface CarRepository extends JpaRepository<Car, Integer>{

}
