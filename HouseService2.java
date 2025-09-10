import java.util.*;

/**
 * House Service Problem: Find minimum cost to get all wanted services
 * 
 * Input: 
 * - List of available services with their prices: (services, price)
 * - List of wanted services
 * 
 * Output:
 * - Minimum cost to get all wanted services
 * - Combination of service packages to choose
 */
public class HouseService2 {
    
    /**
     * Represents a service package with its services and price
     */
    public static class ServicePackage {
        Set<String> services;
        int price;
        int id; // for identification
        
        public ServicePackage(int id, Set<String> services, int price) {
            this.id = id;
            this.services = new HashSet<>(services);
            this.price = price;
        }
        
        @Override
        public String toString() {
            return "Package" + id + "(" + services + ", $" + price + ")";
        }
    }
    
    /**
     * Result class to hold the solution
     */
    public static class Result {
        int minCost;
        List<ServicePackage> selectedPackages;
        
        public Result(int minCost, List<ServicePackage> selectedPackages) {
            this.minCost = minCost;
            this.selectedPackages = new ArrayList<>(selectedPackages);
        }
        
        @Override
        public String toString() {
            return "Minimum Cost: $" + minCost + "\nSelected Packages: " + selectedPackages;
        }
    }
    
    /**
     * Find minimum cost to get all wanted services
     * 
     * @param availablePackages List of available service packages
     * @param wantedServices Set of services we want to cover
     * @return Result object containing minimum cost and selected packages
     */
    public static Result findMinimumCost(List<ServicePackage> availablePackages, Set<String> wantedServices) {
        // TODO: Implement your algorithm here
        // getting the wanted Service map
        Map<String, Integer> serviceMap = new HashMap<>();
        int count = 0;
        for(String service : wantedServices) {
            serviceMap.put(service, count++);
        }

        // total wanted service
        int allWantedService = (1 << wantedServices.size()) - 1;

        // dp array
        long[] dp = new long[allWantedService + 1];
        // dp fill with max value
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        // Package
        ServicePackage[] pkg = new ServicePackage[allWantedService + 1];
        // previous mask to tracking the previous package

        int[] prev = new int[allWantedService + 1];

        // starting checking mask from the 00000 -> 11111
        for(int i = 0; i < dp.length; i++) {
            int currentMask = i;
            
            for(ServicePackage availablePackage : availablePackages) {
                int nextMask = currentMask;
                for(String service : availablePackage.services) {
                    if (serviceMap.containsKey(service)) {
                        nextMask |= (1 << serviceMap.get(service));
                    }
                }
                // if the nextMask's price is bigger than the previous plus the current package price, lets update it
                if (dp[currentMask] + availablePackage.price < dp[nextMask]) {
                    dp[nextMask] = dp[currentMask] + availablePackage.price;
                    pkg[nextMask] = availablePackage;
                    prev[nextMask] = currentMask;
                }
            }
        }
        if (dp[dp.length - 1] == Integer.MAX_VALUE) {
            return new Result(-1, new ArrayList<>());
        }
        List<ServicePackage> result = new ArrayList<>();
        int currentService = allWantedService;
        while(currentService != 0 && pkg[currentService] != null) {
            result.add(pkg[currentService]);
            currentService = prev[currentService];
        }

        return new Result((int)dp[allWantedService], result);
    }
    
    /**
     * Helper method to create service packages from input format
     */
    public static List<ServicePackage> createPackages(String[][] packageData) {
        List<ServicePackage> packages = new ArrayList<>();
        
        for (int i = 0; i < packageData.length; i++) {
            Set<String> services = new HashSet<>();
            
            // Last element is price, rest are services
            for (int j = 0; j < packageData[i].length - 1; j++) {
                services.add(packageData[i][j].toLowerCase().trim());
            }
            int price = Integer.parseInt(packageData[i][packageData[i].length - 1]);
            
            packages.add(new ServicePackage(i + 1, services, price));
        }
        
        return packages;
    }
    
    /**
     * Test method with comprehensive examples
     */
    public static void main(String[] args) {
        // Test case 1: Basic example from description
        System.out.println("=== Test Case 1: Basic Example ===");
        String[][] packageData1 = {
            {"wifi", "50"},
            {"parking", "30"},
            {"parking", "tv", "70"}
        };
        
        List<ServicePackage> packages1 = createPackages(packageData1);
        Set<String> wanted1 = new HashSet<>(Arrays.asList("wifi", "parking"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages1) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted1);
        System.out.println("Expected: Minimum cost $80 (wifi $50 + parking $30)");
        
        Result result1 = findMinimumCost(packages1, wanted1);
        System.out.println("Your result: " + result1);
        
        // Test case 2: Multiple optimal solutions
        System.out.println("\n=== Test Case 2: Multiple Ways to Achieve Same Cost ===");
        String[][] packageData2 = {
            {"wifi", "30"},
            {"parking", "20"},
            {"tv", "25"},
            {"wifi", "parking", "50"},
            {"parking", "tv", "45"},
            {"wifi", "tv", "55"}
        };
        
        List<ServicePackage> packages2 = createPackages(packageData2);
        Set<String> wanted2 = new HashSet<>(Arrays.asList("wifi", "parking"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages2) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted2);
        System.out.println("Expected: Minimum cost $50 (either combined package or separate)");
        
        Result result2 = findMinimumCost(packages2, wanted2);
        System.out.println("Your result: " + result2);
        
        // Test case 3: Bundle is better than individual
        System.out.println("\n=== Test Case 3: Bundle Better Than Individual ===");
        String[][] packageData3 = {
            {"wifi", "60"},
            {"parking", "40"},
            {"tv", "50"},
            {"gym", "35"},
            {"wifi", "parking", "tv", "gym", "120"}
        };
        
        List<ServicePackage> packages3 = createPackages(packageData3);
        Set<String> wanted3 = new HashSet<>(Arrays.asList("wifi", "parking", "tv"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages3) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted3);
        System.out.println("Expected: Minimum cost $120 (bundle cheaper than $150 individual)");
        
        Result result3 = findMinimumCost(packages3, wanted3);
        System.out.println("Your result: " + result3);
        
        // Test case 4: Complex overlapping services
        System.out.println("\n=== Test Case 4: Complex Overlapping Services ===");
        String[][] packageData4 = {
            {"internet", "wifi", "45"},
            {"parking", "garage", "35"},
            {"tv", "cable", "streaming", "60"},
            {"gym", "pool", "40"},
            {"wifi", "streaming", "50"},
            {"garage", "security", "55"},
            {"internet", "cable", "security", "80"},
            {"pool", "spa", "hottub", "70"}
        };
        
        List<ServicePackage> packages4 = createPackages(packageData4);
        Set<String> wanted4 = new HashSet<>(Arrays.asList("wifi", "parking", "tv", "security"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages4) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted4);
        System.out.println("Expected: Find optimal combination considering overlaps");
        
        Result result4 = findMinimumCost(packages4, wanted4);
        System.out.println("Your result: " + result4);
        
        // Test case 5: No solution possible
        System.out.println("\n=== Test Case 5: No Solution Possible ===");
        Set<String> wanted5 = new HashSet<>(Arrays.asList("wifi", "parking", "nonexistent"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages1) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted5);
        System.out.println("Expected: No solution (-1 cost)");
        
        Result result5 = findMinimumCost(packages1, wanted5);
        System.out.println("Your result: " + result5);
        
        // Test case 6: Large scale test
        System.out.println("\n=== Test Case 6: Large Scale Test ===");
        String[][] packageData6 = {
            {"service1", "service2", "100"},
            {"service2", "service3", "90"},
            {"service3", "service4", "80"},
            {"service4", "service5", "70"},
            {"service1", "service3", "service5", "180"},
            {"service2", "service4", "120"},
            {"service1", "service4", "130"},
            {"service2", "service5", "110"},
            {"service1", "service2", "service3", "service4", "service5", "300"}
        };
        
        List<ServicePackage> packages6 = createPackages(packageData6);
        Set<String> wanted6 = new HashSet<>(Arrays.asList("service1", "service2", "service3", "service4", "service5"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages6) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted6);
        System.out.println("Expected: Find if bundle ($300) or combination is better");
        
        Result result6 = findMinimumCost(packages6, wanted6);
        System.out.println("Your result: " + result6);
        
        // Test case 7: Edge case - empty wanted services
        System.out.println("\n=== Test Case 7: Empty Wanted Services ===");
        Set<String> wanted7 = new HashSet<>();
        
        System.out.println("Wanted services: " + wanted7);
        System.out.println("Expected: Cost $0, no packages selected");
        
        Result result7 = findMinimumCost(packages1, wanted7);
        System.out.println("Your result: " + result7);
        
        // Test case 8: Single service multiple packages
        System.out.println("\n=== Test Case 8: Single Service, Multiple Package Options ===");
        String[][] packageData8 = {
            {"wifi", "100"},
            {"wifi", "internet", "80"},
            {"wifi", "premium", "120"},
            {"wifi", "basic", "50"}
        };
        
        List<ServicePackage> packages8 = createPackages(packageData8);
        Set<String> wanted8 = new HashSet<>(Arrays.asList("wifi"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages8) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted8);
        System.out.println("Expected: Minimum cost $50 (cheapest wifi option)");
        
        Result result8 = findMinimumCost(packages8, wanted8);
        System.out.println("Your result: " + result8);
    }
}
