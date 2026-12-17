package com.ranjit.AI_website_building_platform.account_service.dto.subscription;

import com.ranjit.AI_website_building_platform.common_lib.dto.PlanDto;

import java.time.Instant;

public record SubscriptionResponse(
        PlanDto plan,
        String status,
        Instant currentPeriodEnd,
        Long tokensUsedThisCycle
) {
}
