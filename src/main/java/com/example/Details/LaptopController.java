package com.example.Details;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LaptopController {
	@Autowired
	private LaptopService lapser;
	
	@GetMapping("view")
	public List<Laptop> show(){
		return lapser.view();
	}

}
