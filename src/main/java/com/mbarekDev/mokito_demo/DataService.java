package com.mbarekDev.mokito_demo;

import org.springframework.stereotype.Service;

@Service
public class DataService {
    
    public String retrieveData() {
        // Simulate some data retrieval logic
        return "Data from DataService";
    }
    
    public int calculateSum(int[] data) {
        int sum = 0;
        for (int value : data) {
            sum += value;
        }
        return sum;
    }
    
    public String processData(String input) {
        if (input == null || input.isEmpty()) {
            return "Empty input";
        }
        return "Processed: " + input.toUpperCase();
    }
}
