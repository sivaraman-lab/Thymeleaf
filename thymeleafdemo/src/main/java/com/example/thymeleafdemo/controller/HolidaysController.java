package com.example.thymeleafdemo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.thymeleafdemo.model.Holiday;
import com.example.thymeleafdemo.repository.HolidaysRepository;

@Controller
public class HolidaysController {
	
	@Autowired
	public HolidaysRepository holidaysRepository;
	
	
	@GetMapping("/holidays/{display}")
	public String displayHolidays(@PathVariable String display,Model model) {
		
		if(null != display && display.equalsIgnoreCase("all")) {
			model.addAttribute("festival",true);
			model.addAttribute("federal",true);
		} else if(display.equalsIgnoreCase(Holiday.Type.FEDERAL.toString())){
			model.addAttribute("federal",true);
		}else if(display.equalsIgnoreCase(Holiday.Type.FESTIVAL.toString())) {
			model.addAttribute("festival",true);
		}
		
//		model.addAttribute("festival",festival);
//		model.addAttribute("federal",federal);
		
		List<Holiday> listOfHolidays= holidaysRepository.findAll();
		
		Holiday.Type[] types= Holiday.Type.values();
		
		for(Holiday.Type type: types) {
			
			model.addAttribute(type.toString(),
					(listOfHolidays.stream().filter(holiday -> holiday.getType().equals(type)).collect(Collectors.toList())));
		}
		
		return "holidays.html";
		
	}

}
