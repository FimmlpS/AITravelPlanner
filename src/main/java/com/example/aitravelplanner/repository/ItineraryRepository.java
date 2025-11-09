package com.example.aitravelplanner.repository;

import com.example.aitravelplanner.model.Itinerary;
import com.example.aitravelplanner.model.TravelPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItineraryRepository extends JpaRepository<Itinerary, Long> {

    List<Itinerary> findByTravelPlan(TravelPlan travelPlan);
    List<Itinerary> findByTravelPlanId(Long travelPlanId);
    List<Itinerary> findByTravelPlanIdAndDayNumber(Long travelPlanId, Integer dayNumber);
    Optional<Itinerary> findByIdAndTravelPlanId(Long id, Long travelPlanId);
}