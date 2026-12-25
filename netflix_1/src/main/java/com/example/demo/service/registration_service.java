package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registration_service {
	public String registration(registration r);
	public String registrations(List<registration> re);
	public String deletebyid(Integer id);
	public String deletebyemail(String email);
	public String deletebymobilenumber(Long mobilenumber);
	public String deletebyusername(String username);
	public  Optional<registration> registrationdatabyid(Integer id);
	public registration registrationdatabyemail(String email);
	public registration registrationdatabyusername(String username);
	public registration registrationdatabymobilenumber(Long mobilenumber);
	public List<registration>getalldetails();

}
