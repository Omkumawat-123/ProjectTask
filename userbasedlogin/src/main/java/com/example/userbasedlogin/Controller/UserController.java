package com.example.userbasedlogin.Controller;

import com.example.userbasedlogin.Entity.User;
import com.example.userbasedlogin.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    @Autowired
    UserService service;

    @GetMapping("/")
    public String showLoginPage() {
        return "login";
    }


    @GetMapping("/login")
    public String showLoginPageAgain() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/registerUser")
    public String registerUser(@ModelAttribute User user, Model model) {
        service.saveUser(user);
        model.addAttribute("msg", "Registration Successful");
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {

        User user = service.validateLogin(email, password);

        if (user == null) {
            model.addAttribute("error", "Invalid Credentials");
            return "login";
        }

        switch (user.getRole().toUpperCase()) {
            case "ADMIN": return "admin-dashboard";
            case "EMPLOYEE": return "employee-dashboard";
            case "HR": return "hr-dashboard";
            default:
                model.addAttribute("error", "Role Not Found");
                return "login";
        }
    }
}
