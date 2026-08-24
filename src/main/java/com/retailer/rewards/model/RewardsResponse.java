package com.retailer.rewards.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RewardsResponse {
    private Long customerId;
    private String name;
    private Map<String,Integer> monthlyRewards;
    private Integer totalRewards;
}
