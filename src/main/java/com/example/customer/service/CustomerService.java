package com.example.customer.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.customer.entity.Customer;
import com.example.customer.exception.CustomerNotFoundException;
import com.example.customer.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public List<Customer> findAll() {
		return customerRepository.findAll();
	}
	
	public void save(Customer customer) {

		LocalDateTime now = LocalDateTime.now();
		
		customer.setCreatedAt(now);
		customer.setUpdatedAt(now);
		
		customerRepository.save(customer);
	}
	
	public Customer findById(Long id) {
		return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("顧客が見つかりません"));
	}
	
	public void update(Long id, Customer customer) {
		Customer existingCustomer = customerRepository.findById(id).orElse(null);
		
		existingCustomer.setName(customer.getName());
		existingCustomer.setEmail(customer.getEmail());
		existingCustomer.setPhone(customer.getPhone());
		existingCustomer.setAddress(customer.getAddress());
		
		existingCustomer.setUpdatedAt(LocalDateTime.now());
		
		customerRepository.save(existingCustomer);
	}
	
	public void delete(Long id) {
		customerRepository.deleteById(id);
	}
	
	public List<Customer> searchByName(String name) {
		return customerRepository.findByNameContaining(name);
	}

}
