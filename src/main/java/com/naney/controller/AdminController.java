package com.naney.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.naney.model.Car;
import com.naney.model.Driver;
import com.naney.service.CarService;
import com.naney.service.DriverService;

@Controller
public class AdminController {
	
	@Autowired
	private CarService carService;
	
	@Autowired
	private DriverService driverService;
	
	@PostMapping("/saveCar")
	public String saveCar(@ModelAttribute Car car) {
		Car saveCar = carService.saveCar(car);
		
		if (!ObjectUtils.isEmpty(saveCar)) {
			System.out.println("Enregistrement réussi !");
		} else {
			System.out.println("Erreur sur le serveur; Echéc enregistrement !");
		}
		
		return "redirect:/listCar";
	}
	
	@GetMapping("/")
	public String index() {
		return "/index";
	}
	
	@GetMapping("/addCar")
	public String addCar() {
		return "add_car.html";
	}
	
	@PostMapping("/saveDriver")
	public String saveDriver(@ModelAttribute Driver driver, @RequestParam("driverImage") MultipartFile driverImageFile) throws IOException {
		
		String imageName = driverImageFile.isEmpty() ? "default.jpg" : driverImageFile.getOriginalFilename();
		
		driver.setImage(imageName);
		
		Driver saveDriver = driverService.saveDriver(driver);
		
		if (!ObjectUtils.isEmpty(saveDriver)) {
			
			File saveFile = new ClassPathResource("static/img").getFile();
			
			Path path = Paths.get(saveFile.getAbsolutePath() + 
					File.separator + "driver_img" + 
					File.separator + driverImageFile.getOriginalFilename());
			
			System.out.println(path);
			Files.copy(driverImageFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

			
			System.out.println("Chauffeur enregistré avec succès !");
		} else {
			System.out.println("Erreur sur le serveur; Echéc enregistrement !");
		}
		
		return "redirect:/listDriver";
		
	}
	
	@GetMapping("/addDriver")
	public String addDriver() {
		return "add_driver.html";
	}
	
	@GetMapping("/listCar")
	public String list_car(Model m) {
		List<Car> car = carService.getAllCar();
		m.addAttribute("car", car);
		return "list_car.html";
	}
	
	@GetMapping("/listDriver")
	public String list_driver(Model m) {
		List<Driver> driver = driverService.getAllDriver();
		m.addAttribute("driver", driver);
		return "list_driver.html";
	}

}
