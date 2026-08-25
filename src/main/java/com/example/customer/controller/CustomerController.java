package com.example.customer.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.customer.entity.Customer;
import com.example.customer.exception.CustomerNotFoundException;
import com.example.customer.service.CustomerService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CustomerController {
	
	private final CustomerService customerService;
	
	@GetMapping("/customers")
	public String list(Model model) {
		
		List<Customer> customers = customerService.findAll();
		model.addAttribute("customers",customers);
		return "customers";
		
	}
	@GetMapping("/customers/search")
	public String search(@RequestParam String name, Model model) {
		List<Customer> customers;
		
		if (name.isBlank()) {
			 customers = customerService.findAll();
		}else {
			customers = customerService.searchByName(name);
		}
		
		
		model.addAttribute("customers", customers);
		return "customers";
	}
	
	@GetMapping("/customers/new")
	public String createForm(Model model) {
		model.addAttribute("customer", new Customer());
		return "customer-form";
	}
	
	@GetMapping("/customers/{id}")
	public String detail(@PathVariable Long id, Model model) {
		Customer customer = customerService.findById(id);
		model.addAttribute("customer", customer);
		return "customer-detail";
	}
	
	@GetMapping("/customers/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		Customer customer = customerService.findById(id);
		model.addAttribute("customer", customer);
		return "customer-edit";
	}
	
	@PostMapping("/customers")
	public String create(@Valid Customer customer, BindingResult bindingResult, Model model){
		if(bindingResult.hasErrors()) {
			return "customer-form";
		}
		customerService.save(customer);
		return "redirect:/customers";
	}
	
	@PostMapping("/customers/{id}")
	public String update(@PathVariable Long id, @Valid Customer customer,BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "customer-edit";
		}
		customerService.update(id, customer);
		return "redirect:/customers/" + id;
	}
	
	@PostMapping("/customers/{id}/delete")
	public String delete(@PathVariable Long id) {
		customerService.delete(id);
		return "redirect:/customers";
	}
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public String handleCustomerNotFound(CustomerNotFoundException e, Model model) {
		model.addAttribute("message", e.getMessage());
		return "error";
	}

}
