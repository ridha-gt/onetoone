package com.example.Details;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
	@Autowired
	public LaptopRepository laprep;

	public List<Laptop> view(){
		return laprep.findAll();
	}

}
