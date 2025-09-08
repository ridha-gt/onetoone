package com.example.Details;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeController {
	@Autowired
	private EmployeService empService;
	
	@PostMapping("/save")
	public Employe saveEmploye(@RequestBody EmployLap emplap){
	return empService.saveemp(emplap);
	}
}
 