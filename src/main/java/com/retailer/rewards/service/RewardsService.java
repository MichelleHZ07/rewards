package com.retailer.rewards.service;


import com.retailer.rewards.entity.Customer;
import com.retailer.rewards.entity.Transaction;
import com.retailer.rewards.exception.CustomerNotFoundException;
import com.retailer.rewards.model.RewardsResponse;
import com.retailer.rewards.repository.CustomerRepository;
import com.retailer.rewards.repository.TransactionRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Data
@RequiredArgsConstructor
public class RewardsService {
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public RewardsResponse getRewards(Long customerId){
        //check if customer is existed, if no throw exception
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
        // get list of transactions of this customer
        List<Transaction> transactions = transactionRepository.findByCustomerCustomerId(customerId);

        Map<String,Integer> monthlyRewards = new HashMap<>();
        int totalRewards =0;
        // iterate the transactions, calculate total rewards and rewards for each month(and put in the map)
        for (Transaction t : transactions){
            int points = calculatePoints(t.getAmount());
            String month = t.getTransactionDate().getMonth().toString();
            monthlyRewards.merge(month, points, Integer::sum);
            totalRewards += points;
        }
        return new RewardsResponse(customerId,customer.getName(),monthlyRewards,totalRewards);


    }

    static int calculatePoints(double amount){
        if(amount > 100){
            return (int)(50+ 2*(amount-100));
        }else if (amount > 50){
            return (int)(amount - 50);
        }else{
            return 0;
        }
    }
}
