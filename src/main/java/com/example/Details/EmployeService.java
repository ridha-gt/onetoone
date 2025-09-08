package com.example.Details;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeService {
	@Autowired
	private EmployeRepository emprep;
	@Autowired
	private LaptopRepository laprep;
	
	public Employe saveemp(EmployLap bpo) {
		Laptop l=new Laptop();
		l.setName(bpo.getLapname());
		l.setDescrption(bpo.getDescrption());
		laprep.save(l);
		
		Employe e=new Employe();
		e.setName(bpo.getEmpname());
		e.setCity(bpo.getCity());
		e.setLap(l);
		emprep.save(e);
		return e;
		
	}

}
