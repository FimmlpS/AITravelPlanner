package com.example.aitravelplanner.service;

import com.example.aitravelplanner.model.TravelPlan;
import com.example.aitravelplanner.model.Itinerary;
import com.example.aitravelplanner.model.Expense;
import com.example.aitravelplanner.repository.TravelPlanRepository;
import com.example.aitravelplanner.repository.ItineraryRepository;
import com.example.aitravelplanner.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TravelPlanService {

    @Autowired
    private TravelPlanRepository travelPlanRepository;

    @Autowired
    private ItineraryRepository itineraryRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    // 创建旅行计划
    @Transactional
    public TravelPlan createTravelPlan(TravelPlan travelPlan) {
        return travelPlanRepository.save(travelPlan);
    }

    // 获取用户的所有旅行计划
    public List<TravelPlan> getUserTravelPlans(Long userId) {
        return travelPlanRepository.findByUserId(userId);
    }

    // 获取特定旅行计划
    public Optional<TravelPlan> getTravelPlanById(Long planId) {
        return travelPlanRepository.findById(planId);
    }

    // 检查旅行计划是否属于用户
    public boolean isPlanOwnedByUser(Long planId, Long userId) {
        return travelPlanRepository.findByIdAndUserId(planId, userId).isPresent();
    }

    // 更新旅行计划
    @Transactional
    public Optional<TravelPlan> updateTravelPlan(Long planId, TravelPlan updatedPlan) {
        return travelPlanRepository.findById(planId)
                .map(plan -> {
                    plan.setTitle(updatedPlan.getTitle());
                    plan.setDestination(updatedPlan.getDestination());
                    plan.setStartDate(updatedPlan.getStartDate());
                    plan.setEndDate(updatedPlan.getEndDate());
                    // 计算并设置天数
                    if (updatedPlan.getStartDate() != null && updatedPlan.getEndDate() != null) {
                        plan.setDays((int) (updatedPlan.getEndDate().toEpochDay() - updatedPlan.getStartDate().toEpochDay()) + 1);
                    }
                    plan.setBudget(updatedPlan.getBudget());
                    plan.setDescription(updatedPlan.getDescription());
                    return travelPlanRepository.save(plan);
                });
    }

    // 删除旅行计划
    @Transactional
    public boolean deleteTravelPlan(Long planId) {
        // 先删除相关的行程和费用
        itineraryRepository.findByTravelPlanId(planId).forEach(itinerary -> {
            itineraryRepository.delete(itinerary);
        });
        
        expenseRepository.findByTravelPlanId(planId).forEach(expense -> {
            expenseRepository.delete(expense);
        });
        
        // 然后删除旅行计划
        if (travelPlanRepository.existsById(planId)) {
            travelPlanRepository.deleteById(planId);
            return true;
        }
        return false;
    }

    // 添加行程到旅行计划
    @Transactional
    public Itinerary addItinerary(Long planId, Itinerary itinerary) {
        return travelPlanRepository.findById(planId)
                .map(plan -> {
                    itinerary.setTravelPlan(plan);
                    return itineraryRepository.save(itinerary);
                })
                .orElseThrow(() -> new RuntimeException("Travel plan not found"));
    }

    // 获取旅行计划的所有行程
    public List<Itinerary> getPlanItineraries(Long planId) {
        return itineraryRepository.findByTravelPlanId(planId);
    }

    // 添加费用到旅行计划
    @Transactional
    public Expense addExpense(Long planId, Expense expense) {
        return travelPlanRepository.findById(planId)
                .map(plan -> {
                    expense.setTravelPlan(plan);
                    return expenseRepository.save(expense);
                })
                .orElseThrow(() -> new RuntimeException("Travel plan not found"));
    }

    // 获取旅行计划的所有费用
    public List<Expense> getPlanExpenses(Long planId) {
        return expenseRepository.findByTravelPlanId(planId);
    }

    // 计算旅行计划的总花费
    public Double calculateTotalExpenses(Long planId) {
        return expenseRepository.findByTravelPlanId(planId)
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }
}