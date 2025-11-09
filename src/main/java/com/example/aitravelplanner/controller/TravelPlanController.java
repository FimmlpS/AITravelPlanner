package com.example.aitravelplanner.controller;

import com.example.aitravelplanner.model.TravelPlan;
import com.example.aitravelplanner.model.Itinerary;
import com.example.aitravelplanner.model.Expense;
import com.example.aitravelplanner.model.User;
import com.example.aitravelplanner.service.TravelPlanService;
import com.example.aitravelplanner.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/travel-plans")
public class TravelPlanController {

    @Autowired
    private TravelPlanService travelPlanService;
    
    @Autowired
    private UserService userService;

    // 显示创建旅行计划页面
    @GetMapping("/create")
    public String showCreatePlanForm(Model model) {
        model.addAttribute("travelPlan", new TravelPlan());
        return "pages/travel-plan-create";
    }

    // 创建旅行计划
    @PostMapping("/create")
    public String createTravelPlan(@ModelAttribute TravelPlan travelPlan, Principal principal) {
        // 设置当前用户为旅行计划所有者
        Long userId = getCurrentUserId(principal);
        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        travelPlan.setUser(user);
        
        TravelPlan savedPlan = travelPlanService.createTravelPlan(travelPlan);
        return "redirect:/travel-plans/" + savedPlan.getId();
    }

    // 显示旅行计划详情
    @GetMapping("/{id}")
    public String showTravelPlanDetails(@PathVariable Long id, Model model, Principal principal) {
        Long userId = getCurrentUserId(principal);
        
        // 检查权限
        if (!travelPlanService.isPlanOwnedByUser(id, userId)) {
            return "redirect:/dashboard";
        }
        
        TravelPlan travelPlan = travelPlanService.getTravelPlanById(id)
                .orElseThrow(() -> new RuntimeException("Travel plan not found"));
        
        List<Itinerary> itineraries = travelPlanService.getPlanItineraries(id);
        List<Expense> expenses = travelPlanService.getPlanExpenses(id);
        Double totalExpenses = travelPlanService.calculateTotalExpenses(id);
        
        model.addAttribute("travelPlan", travelPlan);
        model.addAttribute("itineraries", itineraries);
        model.addAttribute("expenses", expenses);
        model.addAttribute("totalExpenses", totalExpenses);
        model.addAttribute("newItinerary", new Itinerary());
        model.addAttribute("newExpense", new Expense());
        
        return "pages/travel-plan-detail";
    }

    // 显示编辑旅行计划页面
    @GetMapping("/{id}/edit")
    public String showEditPlanForm(@PathVariable Long id, Model model, Principal principal) {
        Long userId = getCurrentUserId(principal);
        
        // 检查权限
        if (!travelPlanService.isPlanOwnedByUser(id, userId)) {
            return "redirect:/dashboard";
        }
        
        TravelPlan travelPlan = travelPlanService.getTravelPlanById(id)
                .orElseThrow(() -> new RuntimeException("Travel plan not found"));
        
        model.addAttribute("travelPlan", travelPlan);
        return "pages/travel-plan-edit";
    }

    // 更新旅行计划
    @PostMapping("/{id}/edit")
    public String updateTravelPlan(@PathVariable Long id, @ModelAttribute TravelPlan travelPlan, Principal principal) {
        Long userId = getCurrentUserId(principal);
        
        // 检查权限
        if (!travelPlanService.isPlanOwnedByUser(id, userId)) {
            return "redirect:/dashboard";
        }
        
        // 确保用户引用不变
        travelPlanService.updateTravelPlan(id, travelPlan);
        return "redirect:/travel-plans/" + id;
    }

    // 删除旅行计划
    @PostMapping("/{id}/delete")
    public String deleteTravelPlan(@PathVariable Long id, Principal principal) {
        Long userId = getCurrentUserId(principal);
        
        // 检查权限
        if (!travelPlanService.isPlanOwnedByUser(id, userId)) {
            return "redirect:/dashboard";
        }
        
        travelPlanService.deleteTravelPlan(id);
        return "redirect:/dashboard";
    }

    // 添加行程
    @PostMapping("/{id}/itineraries")
    public String addItinerary(@PathVariable Long id, @ModelAttribute Itinerary itinerary, Principal principal) {
        Long userId = getCurrentUserId(principal);
        
        // 检查权限
        if (!travelPlanService.isPlanOwnedByUser(id, userId)) {
            return "redirect:/dashboard";
        }
        
        travelPlanService.addItinerary(id, itinerary);
        return "redirect:/travel-plans/" + id;
    }

    // 添加费用
    @PostMapping("/{id}/expenses")
    public String addExpense(@PathVariable Long id, @ModelAttribute Expense expense, Principal principal) {
        Long userId = getCurrentUserId(principal);
        
        // 检查权限
        if (!travelPlanService.isPlanOwnedByUser(id, userId)) {
            return "redirect:/dashboard";
        }
        
        travelPlanService.addExpense(id, expense);
        return "redirect:/travel-plans/" + id;
    }

    // 获取当前用户ID的辅助方法
    private Long getCurrentUserId(Principal principal) {
        if (principal == null) {
            throw new RuntimeException("User not authenticated");
        }
        // 在实际应用中，可能需要从UserDetails中获取用户ID
        // 这里简化处理，假设principal.getName()返回用户ID的字符串表示
        return Long.parseLong(principal.getName());
    }
}