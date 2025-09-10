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
public class HouseService {
    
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
     * Find minimum cost to get all wanted services using dynamic programming with bitmask
     * 
     * @param availablePackages List of available service packages
     * @param wantedServices Set of services we want to cover
     * @return Result object containing minimum cost and selected packages
     */
    public static Result findMinimumCost(List<ServicePackage> availablePackages, Set<String> wantedServices) {
        if (wantedServices.isEmpty()) {
            return new Result(0, new ArrayList<>());
        }
        
        // Create mapping from service name to bit position
        List<String> serviceList = new ArrayList<>(wantedServices);
        Map<String, Integer> serviceToBit = new HashMap<>();
        for (int i = 0; i < serviceList.size(); i++) {
            serviceToBit.put(serviceList.get(i), i);
        }
        
        int n = wantedServices.size();
        int fullMask = (1 << n) - 1; // All services covered
        
        // dp[mask] = minimum cost to achieve this mask of services
        int[] dp = new int[1 << n];
        ServicePackage[] bestPackage = new ServicePackage[1 << n]; // Track which package led to this state
        int[] prevMask = new int[1 << n]; // Track previous state for reconstruction
        
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0; // Base case: no services needed costs 0
        
        // For each state (mask of covered services)
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == Integer.MAX_VALUE) continue;
            
            // Try each available package
            for (ServicePackage pkg : availablePackages) {
                int newMask = mask;
                
                // Add services from this package to current mask
                for (String service : pkg.services) {
                    if (serviceToBit.containsKey(service)) {
                        newMask |= (1 << serviceToBit.get(service));
                    }
                }
                
                // Update if we found a better solution
                if (dp[mask] + pkg.price < dp[newMask]) {
                    dp[newMask] = dp[mask] + pkg.price;
                    bestPackage[newMask] = pkg;
                    prevMask[newMask] = mask;
                }
            }
        }
        
        // Check if solution exists
        if (dp[fullMask] == Integer.MAX_VALUE) {
            return new Result(-1, new ArrayList<>()); // No solution possible
        }
        
        // Reconstruct solution
        List<ServicePackage> selectedPackages = new ArrayList<>();
        int currentMask = fullMask;
        
        while (currentMask != 0) {
            selectedPackages.add(bestPackage[currentMask]);
            currentMask = prevMask[currentMask];
        }
        
        Collections.reverse(selectedPackages);
        return new Result(dp[fullMask], selectedPackages);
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
     * Test method with examples
     */
    public static void main(String[] args) {
        // Test case 1: From the description
        System.out.println("=== Test Case 1 ===");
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
        
        Result result1 = findMinimumCost(packages1, wanted1);
        System.out.println("\nSolution:");
        System.out.println(result1);
        
        // Test case 2: More complex example
        System.out.println("\n=== Test Case 2 ===");
        String[][] packageData2 = {
            {"wifi", "internet", "40"},
            {"parking", "25"},
            {"tv", "cable", "35"},
            {"wifi", "parking", "tv", "80"},
            {"internet", "cable", "45"}
        };
        
        List<ServicePackage> packages2 = createPackages(packageData2);
        Set<String> wanted2 = new HashSet<>(Arrays.asList("wifi", "parking", "tv"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages2) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted2);
        
        Result result2 = findMinimumCost(packages2, wanted2);
        System.out.println("\nSolution:");
        System.out.println(result2);
        
        // Test case 3: No solution possible
        System.out.println("\n=== Test Case 3 (No Solution) ===");
        Set<String> wanted3 = new HashSet<>(Arrays.asList("wifi", "parking", "gym"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages1) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted3);
        
        Result result3 = findMinimumCost(packages1, wanted3);
        System.out.println("\nSolution:");
        if (result3.minCost == -1) {
            System.out.println("No solution possible - not all services are available");
        } else {
            System.out.println(result3);
        }

        // Test case 4: More complex example
        System.out.println("\n=== Test Case 4 ===");
        String[][] packageData4 = {
            {"hottub", "internet", "50"},
            {"parking", "15"},
            {"tv", "cable", "35"},
            {"wifi", "parking", "tv", "40"},
            {"internet", "cable", "45"},
            {"hottub", "wifi", "tv", "100"}
        };
        
        List<ServicePackage> packages4 = createPackages(packageData4);
        Set<String> wanted4 = new HashSet<>(Arrays.asList("hottub", "internet", "cable"));
        
        System.out.println("Available packages:");
        for (ServicePackage pkg : packages4) {
            System.out.println("  " + pkg);
        }
        System.out.println("Wanted services: " + wanted4);

        Result result4 = findMinimumCost(packages4, wanted4);
        System.out.println("\nSolution:");
        System.out.println(result4);
    }
}
