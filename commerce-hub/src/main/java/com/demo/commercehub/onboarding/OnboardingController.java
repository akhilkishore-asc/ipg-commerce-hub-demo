package com.demo.commercehub.onboarding;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/** POST /merchants — replaces CICS transaction ONB1 (online) and the IPGNIGHT batch step. */
@RestController
public class OnboardingController {

    private final OnboardingService service;

    public OnboardingController(OnboardingService service) {
        this.service = service;
    }

    @PostMapping("/merchants")
    public BoardingResponse board(@RequestBody BoardingRequest request) {
        return service.boardMerchant(request);
    }
}
