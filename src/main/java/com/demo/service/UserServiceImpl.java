package com.demo.service;
import java.util.ArrayList;
import java.util.List;


import com.demo.model.Admin;
import com.demo.repository.AdminRepository;
import com.demo.repository.UserRepository;
import com.demo.validation.UserAdmin;
import com.demo.validation.UserRegValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demo.model.User;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	public UserRepository ur;
	
	@Autowired
	public AdminRepository ar;


	public String addUser(User u) {	
		UserRegValidation urv = new UserRegValidation();
		if(ur.existsById(u.getUsername())  || "AVA".equalsIgnoreCase(u.getUsername().substring(0,3))) {
			return "user name already exists";
		}
		else {
			List<User> us = ur.findAll();
			if(urv.valEmail(us, u.getEmail())) {
				return "Email already registered";
			}
			else if(urv.valMobile(us, u.getMobile())) {
				return "Mobile aready registered";
			}
			ur.save(u);
			return "User registered";
		}
	}//addUser

	@SuppressWarnings("deprecation")
	@Override
	public String verifyLogin(String username, String password) {
		String ack ="";
		if(username.substring(0, 3).equalsIgnoreCase("AVA")) {
			if(ar.existsById(username)) {
				Admin a = ar.getById(username);
				if(a.getPassword().equals(password)) {
					UserAdmin.admin =1;
					UserAdmin.isAdmin = a.getIsAdmin();
					ack +=username;
				}
				else {
					ack +="Wrong username/password";
				}
			}
			else {
				ack +="Wrong username/password";
			}
		}
		else {
			if(ur.existsById(username)) {
				User u = ur.getById(username);
				if(u.getPassword().equals(password)) {
					UserAdmin.user =1;
					ack +=username;
				}
				else {
					ack +="Wrong username/password";
				}
				}
				else {
					ack +="Wrong username/password";
				}
		}
		return ack;
	}//loginVerify

	@Override
	public User userById(String username) {
		if(ur.existsById(username)) {
			User u = ur.getById(username);
			return u;
		}
		else {
			return null;
		}
		
	}

	@Override
	public String updateSD(User u) {
		ur.save(u);
		return "Updated";
		
	}

	@Override
	public List<String> latestSearch(String username) {
		User u = ur.getById(username);
		List<String> l = new ArrayList<>();
		l.add(u.getLastSouce());
		l.add(u.getLastDest());
		return l;
	}

	@Override
	public String updateUser(User u) {
			ur.save(u);
			return "User updated";
		
	}

	@Override
	public boolean verifyemail(String email) {
		List<User> u = ur.findAll();
		for(User us : u) {
			if(us.getEmail().equals(email))  {
				return true;
			}
		}
		return false;
	}



}
