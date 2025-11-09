package com.example.aitravelplanner.repository;

import com.example.aitravelplanner.model.Expense;
import com.example.aitravelplanner.model.TravelPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByTravelPlan(TravelPlan travelPlan);
    List<Expense> findByTravelPlanId(Long travelPlanId);
    List<Expense> findByTravelPlanIdAndCategory(Long travelPlanId, String category);
    Optional<Expense> findByIdAndTravelPlanId(Long id, Long travelPlanId);
}