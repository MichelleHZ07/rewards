package com.retailer.rewards.controller;

import com.retailer.rewards.model.RewardsResponse;
import com.retailer.rewards.service.RewardsService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rewards")
@RequiredArgsConstructor
public class RewardsController {
    private final RewardsService rewardsService;

    @GetMapping("/{customerId}")
    public RewardsResponse getRewards(@PathVariable @Min(1) Long customerId){
        return rewardsService.getRewards(customerId);
    }
}
