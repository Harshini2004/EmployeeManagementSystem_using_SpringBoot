package com.cdgn.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Employee;
import com.cdgn.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	
	@PostMapping("/saveuser")
    public ModelAndView saveEmployee(@ModelAttribute Employee employee) {

        employee.setId(0); // Force INSERT, prevent update error

        Employee emp = service.saveEmployee(employee);

        ModelAndView mav = new ModelAndView("register.jsp");

        if (emp != null) {
            mav.addObject("status", "Employee registered successfully....");
        } else {
            mav.addObject("status", "Employee registration failed");
        }

        return mav;
    }
	
	@RequestMapping("/emplogin")
	public ModelAndView login(@RequestParam String email, @RequestParam String password,HttpSession session) {
		boolean validate = service.existsByEmailAndPassword(email,password);
		ModelAndView mav;
		if(email.equals("admin@codegnan.com")&&password.equals("admin@13")) {
			mav = new ModelAndView("admin.jsp");
			session.setAttribute("email", email);
		}else{
			if(validate) {
				mav = new ModelAndView("view");
				session.setAttribute("email", email);
			}else {
				mav = new ModelAndView("login.jsp");
				mav.addObject("status","Invalid Crendentials...");
			}
		}
		return mav;
	}
	
	@RequestMapping("/findAll")
	public ModelAndView findAllEmployee(@ModelAttribute Employee employee) {
		List<Employee> emplist = service.findAll();
		ModelAndView mav = new ModelAndView("viewemps.jsp");
		mav.addObject("emplist",emplist);
		return mav;
	}
	
	@RequestMapping("/delete")
	public ModelAndView deleteById(@RequestParam int id) {
		service.deleteById(id);
		ModelAndView mav = new ModelAndView("findAll");
		return mav;
	}
	
	@RequestMapping("/edituser")
	public ModelAndView UpdateEmployee(@ModelAttribute Employee employee) {
		Employee emp = service.saveEmployee(employee);
        ModelAndView mav = new ModelAndView("findAll");
        mav.addObject("employee1",emp);
		return mav;
	}
	
	@RequestMapping("/search")
    public ModelAndView findById(@RequestParam int id) {
    	Employee employee=service.findById(id);
    	
    	ModelAndView mav;
    	if(employee!=null) {
    		mav = new ModelAndView("viewemp.jsp");
        	mav.addObject("employee",employee);
    		
    	}
    	else {
    		mav = new ModelAndView("search.jsp");
        	mav.addObject("employee","Invalid Id");
    		
    	}

    	return mav;
    }
	
	@RequestMapping("/emplogout")
	public ModelAndView logout(HttpSession session) {
		session.invalidate();
		ModelAndView mav = new ModelAndView("login.jsp");
		return mav;
	}
	
	@RequestMapping("/view")
    public ModelAndView viewProfile(@RequestParam String email, @RequestParam String password) {
    	Employee employee=service.findByEmailAndPassword(email,password);
    	
    	ModelAndView mav;
    	if(employee!=null) {
    		mav = new ModelAndView("userprofile.jsp");
        	mav.addObject("employee",employee);
    		
    	}
    	else {
    		mav = new ModelAndView("login.jsp");
        	mav.addObject("employee","Invalid Id");
    		
    	}

    	return mav;
    }
}
