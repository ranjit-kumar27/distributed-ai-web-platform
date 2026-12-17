package com.ranjit.AI_website_building_platform.account_service.repository;


import com.ranjit.AI_website_building_platform.account_service.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlanRepository extends JpaRepository<Plan, Long> {
    Optional<Plan> findByStripePriceId(String id);
}
