package com.ranjit.AI_website_building_platform.account_service.service;


import com.ranjit.AI_website_building_platform.account_service.dto.subscription.CheckoutRequest;
import com.ranjit.AI_website_building_platform.account_service.dto.subscription.CheckoutResponse;
import com.ranjit.AI_website_building_platform.account_service.dto.subscription.PortalResponse;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {


    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request);

    PortalResponse openCustomerPortal();

    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);

}
