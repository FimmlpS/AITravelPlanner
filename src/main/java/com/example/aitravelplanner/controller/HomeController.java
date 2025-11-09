package com.example.aitravelplanner.controller;

import com.example.aitravelplanner.model.User;
import com.example.aitravelplanner.model.TravelPlan;
import com.example.aitravelplanner.service.UserService;
import com.example.aitravelplanner.service.TravelPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private TravelPlanService travelPlanService;

    @GetMapping("/")
    public String index() {
        return "pages/index";
    }

    @GetMapping("/login")
    public String login() {
        return "pages/login";
    }

    @GetMapping("/register")
    public String register() {
        return "pages/register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String email, @RequestParam String password, 
                               @RequestParam String name, Model model) {
        try {
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            user.setName(name);
            
            userService.registerUser(user);
            model.addAttribute("message", "Registration successful! Please login.");
            return "pages/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "pages/register";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        
        // 获取当前用户ID
        Long userId = getCurrentUserId(principal);
        
        // 获取用户的所有旅行计划
        List<TravelPlan> travelPlans = travelPlanService.getUserTravelPlans(userId);
        model.addAttribute("travelPlans", travelPlans);
        
        return "pages/dashboard";
    }

    // 获取当前用户ID的辅助方法
    private Long getCurrentUserId(Principal principal) {
        if (principal == null) {
            throw new RuntimeException("User not authenticated");
        }
        
        // 尝试通过用户名查找用户
        User user = userService.findByEmail(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}