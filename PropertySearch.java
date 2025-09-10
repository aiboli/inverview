import java.util.*;

class PropertySearch {
    public static void main(String[] args) {
        // Example usage
        Property a = new Property("downtown", 5, 1);
        Property b = new Property("downtown", 3, 2);
        Property c = new Property("downtown", 1, 3);
        Property d = new Property("uptown", 4, 4);
        Property e = new Property("uptown", 2, 5);
        List<Property> input = new LinkedList<>();
        input.add(a);
        input.add(b);
        input.add(c);
        input.add(d);
        input.add(e);
        
        // Test the solution
        Solution solution = new Solution(input);
        List<String> result = solution.getGroupSize("downtown", 7);
        System.out.println("Result for downtown, groupSize 7: " + result); 
        List<String> result2 = solution.getGroupSize("downtown", 6);
        System.out.println("Result for downtown, groupSize 6: " + result2);
    }

    static class Property {
        private String location;
        private Integer size;
        private Integer id;
        public Property (String location, Integer size, Integer id) {
            this.location = location;
            this.size = size;
            this.id = id;
        }
    }

    static class Solution {

        HashMap<String, LinkedList<Property>> map;
        
        public Solution(List<Property> list) {
            map = new HashMap<>();
            // write the logic here
            for (Property p : list) {
                if (map.containsKey(p.location)) {
                    map.get(p.location).add(p);
                } else {
                    map.put(p.location, new LinkedList<>());
                    map.get(p.location).add(p);
                }
            }

            for(String loc : map.keySet()) {
                LinkedList<Property> subList = map.get(loc);
                Collections.sort(subList, (a , b) -> {
                    return a.size - b.size;
                });
            }
        }

        public List<String> getGroupSize(String location, int groupSize) {
            if (!map.containsKey(location)) {
                return new ArrayList<>(); // Return empty list if location not found
            }
            
            LinkedList<Property> properties = map.get(location);
            int n = properties.size();
            
            // Calculate total sum to determine upper bound
            int totalSum = 0;
            for (Property p : properties) {
                totalSum += p.size;
            }
            
            // If total sum is less than groupSize, impossible
            if (totalSum < groupSize) {
                return new ArrayList<>();
            }
            
            // DP to find the closest sum >= groupSize
            // dp[i][j] = true if we can achieve sum j using first i properties
            boolean[][] dp = new boolean[n + 1][totalSum + 1];
            dp[0][0] = true;
            
            for (int i = 1; i <= n; i++) {
                Property prop = properties.get(i - 1);
                for (int j = 0; j <= totalSum; j++) {
                    // Don't take current property
                    dp[i][j] = dp[i - 1][j];
                    // Take current property if possible
                    if (j >= prop.size) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j - prop.size];
                    }
                }
            }
            
            // Debug: Print the DP array to show what it looks like
            System.out.println("\nDP Array for location: " + location);
            System.out.println("Properties (sorted by size): ");
            for (int i = 0; i < properties.size(); i++) {
                Property p = properties.get(i);
                System.out.println("  Index " + i + ": size=" + p.size + ", id=" + p.id);
            }
            System.out.println("\nDP Table (rows=properties, cols=possible sums):");
            System.out.print("    ");
            for (int j = 0; j <= totalSum; j++) {
                System.out.printf("%2d ", j);
            }
            System.out.println();
            
            for (int i = 0; i <= n; i++) {
                if (i == 0) {
                    System.out.print("∅   "); // Empty set
                } else {
                    Property p = properties.get(i - 1);
                    System.out.printf("P%d  ", p.id); // Property with this ID
                }
                for (int j = 0; j <= totalSum; j++) {
                    System.out.print(dp[i][j] ? " T " : " F ");
                }
                System.out.println();
            }
            System.out.println("GroupSize needed: " + groupSize);
            
            // Find the smallest sum >= groupSize that's achievable
            int targetSum = -1;
            for (int sum = groupSize; sum <= totalSum; sum++) {
                if (dp[n][sum]) {
                    targetSum = sum;
                    break;
                }
            }
            
            if (targetSum == -1) {
                return new ArrayList<>();
            }
            
            System.out.println("Target sum found: " + targetSum + " (>= " + groupSize + ")");
            
            // Backtrack to find which properties to include
            List<String> result = new ArrayList<>();
            int currentSum = targetSum;
            for (int i = n; i > 0 && currentSum > 0; i--) {
                Property prop = properties.get(i - 1);
                // If we didn't use this property, move to previous
                if (dp[i - 1][currentSum]) {
                    continue;
                }
                // We used this property
                result.add(prop.id.toString());
                currentSum -= prop.size;
            }
            
            // Verify the result meets the minimum requirement
            int actualSum = 0;
            for (String id : result) {
                for (Property p : properties) {
                    if (p.id.toString().equals(id)) {
                        actualSum += p.size;
                        break;
                    }
                }
            }
            System.out.println("Selected properties: " + result + ", Total size: " + actualSum);
            
            // Safety check - this should never happen if algorithm is correct
            if (actualSum < groupSize) {
                System.out.println("ERROR: Result doesn't meet minimum requirement!");
                return new ArrayList<>();
            }
            
            return result;
        }
    }
}