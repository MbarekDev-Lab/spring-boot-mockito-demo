package com.mbarekDev.mokito_demo;

public class SomeBusnessImp {

    private DataService dataService;
    
    // Setter method to inject the mock
    public void setDataService(DataService dataService) {
        this.dataService = dataService;
    }

    public int findTheGreatestFromAllData() {
        int[] data = dataService.retrieveData();

        int greatest = Integer.MIN_VALUE;

        for (int value : data) {
            if (value > greatest) {
                greatest = value;
            }
            return greatest;
            // return Arrays.stream(data).max().orElse(0);
        }

    }

    public interface DataService {

        int[] retrieveData();
    }

class DataServiceStub implements DataService {
    @Override
    public int[] retrieveData() {
        return new int[] {25, 15, 30, 45, 50};
    }
}
