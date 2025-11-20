package com.example.springMVC.controller;
import com.example.springMVC.SpringMvcApplication;
import com.example.springMVC.entity.User;
import com.example.springMVC.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Usercontroller {

    private final SpringMvcApplication springMvcApplication;

    Usercontroller(SpringMvcApplication springMvcApplication) {
        this.springMvcApplication = springMvcApplication;
    }
	
@RequestMapping	("/  ")
public String show() {
	
	return "Login";
		
}
@Autowired
private static UserService service;
@GetMapping( "/login-user")
public static  String loginuser(@RequestParam String username , @RequestParam String password, Model model) {

   User dbuser = service.loginuser(username, password);
   if(dbuser != null) {
	   model.addAttribute("message", "welcome in home page");
	   return "Home";
   }else {
	   model.addAttribute("message", "Invalid Creditials");
	   return "Login";
   }
}

@RequestMapping	("/reg")
public String shows() {

return "Register";
	
}

 @PostMapping("/register-user")
   public String registeruser(@RequestBody User user, Model model) {
	  
	 User reguser = service.registeruser(user);
	 if(reguser != null) {
		 
		 model.addAttribute("message", "Registration Sucessfull....!");
		   return "Login";
	   }else {
		   model.addAttribute("message", "Something went worng");
		   return "Login";
	   }
  	
}

}
