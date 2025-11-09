package com.example.aitravelplanner.repository;

import com.example.aitravelplanner.model.TravelPlan;
import com.example.aitravelplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TravelPlanRepository extends JpaRepository<TravelPlan, Long> {

    List<TravelPlan> findByUser(User user);
    List<TravelPlan> findByUserId(Long userId);
    Optional<TravelPlan> findByIdAndUserId(Long id, Long userId);
    List<TravelPlan> findByDestinationContainingAndUserId(String destination, Long userId);
}