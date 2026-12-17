package com.ranjit.AI_website_building_platform.account_service.repository;


import com.ranjit.AI_website_building_platform.account_service.entity.Subscription;
import com.ranjit.AI_website_building_platform.common_lib.enums.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;
import java.util.Set;

public interface SubscriptionRepository  extends JpaRepository<Subscription, Long> {

    /*
    * Get the current active subscription
    * */
    Optional<Subscription> findByUserIdAndStatusIn(Long userId, Set<SubscriptionStatus> statusSet);

    boolean existsByStripeSubscriptionId(String subscriptionId);

    Optional<Subscription> findByStripeSubscriptionId(String gatewaySubscriptionId);
}
