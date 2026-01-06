package com.example.EMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.EMS.repository.EmployeeRepository;
import com.example.EMS.entity.mvcentity;
import com.example.EMS.repository.EmployeeRepository;

@Controller
public class mvcController {
	
	@Autowired
	EmployeeRepository repository;
	
	@GetMapping({"/","/main"})
	public String loadMain() {
		return "main.html";
	}
	@GetMapping("/add")
	public String addMain() {
		return "add.html";
	}
	
	@PostMapping("/add")
	public String add(mvcentity employee,RedirectAttributes attributes) {
		repository.save(employee);
		attributes.addFlashAttribute("message","Record Added Sucess");
		return "redirect:/main";
	}
	@GetMapping("/manage")
	public String manage(ModelMap map,RedirectAttributes attributes) {
		List<mvcentity>list=repository.findAll();
		if(list.isEmpty()) {
			attributes.addFlashAttribute("message","No Records Present");
			return "redirect:/main";
		}
		map.put("list", list);
		return "view";
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Integer id,RedirectAttributes attributes) {
		repository.deleteById(id);
		attributes.addFlashAttribute("message","Record Deleted Success");
		return "redirect:/manage";
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Integer id,ModelMap map) {
		mvcentity emp=repository.findById(id).get();
		map.put("emp", emp);
		return "edit";
	}
	
	@PostMapping("/update")
	public String update(@ModelAttribute mvcentity employee,RedirectAttributes attributes) {
		repository.save(employee);
		attributes.addFlashAttribute("message","Record Updated Sucess");
		return "redirect:/manage";
	}
}
