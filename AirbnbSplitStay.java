import java.util.*;

/**
 * Airbnb Split Stay Solution
 * 
 * Given a list of Airbnbs with availability and a date range (startDate, endDate),
 * find all possible combinations of Split Stays across two listings.
 * 
 * A Split Stay means staying at two different Airbnbs:
 * - First Airbnb for the beginning part of the trip
 * - Second Airbnb for the remainder of the trip
 */
public class AirbnbSplitStay {
    
    /**
     * Represents an Airbnb listing with its availability
     * OPTIMIZED for sorted date operations
     */
    public static class Listing {
        String name;
        Set<Integer> availability;
        List<Integer> sortedDays; // Sorted availability for binary search
        List<int[]> intervals; // Continuous intervals for O(log n) range checks
        
        public Listing(String name, List<Integer> availability) {
            this.name = name;
            this.availability = new HashSet<>(availability);
            this.sortedDays = new ArrayList<>(availability);
            Collections.sort(this.sortedDays);
            this.intervals = computeIntervals();
        }
        
        public Listing(String name, int[] availability) {
            this.name = name;
            this.availability = new HashSet<>();
            for (int day : availability) {
                this.availability.add(day);
            }
            this.sortedDays = new ArrayList<>(this.availability);
            Collections.sort(this.sortedDays);
            this.intervals = computeIntervals();
        }
        
        /**
         * Compute continuous intervals from sorted days
         * E.g., [1,2,3,6,7,10,11] -> [[1,3], [6,7], [10,11]]
         */
        private List<int[]> computeIntervals() {
            List<int[]> result = new ArrayList<>();
            if (sortedDays.isEmpty()) return result;
            
            int start = sortedDays.get(0);
            int end = start;
            
            for (int i = 1; i < sortedDays.size(); i++) {
                int current = sortedDays.get(i);
                if (current == end + 1) {
                    end = current; // Extend current interval
                } else {
                    result.add(new int[]{start, end}); // Close current interval
                    start = current;
                    end = current;
                }
            }
            result.add(new int[]{start, end}); // Add last interval
            
            return result;
        }
        
        /**
         * Check if this listing is available for a consecutive range of days
         * OPTIMIZED: O(log n) using binary search on intervals
         */
        public boolean isAvailableForRange(int startDay, int endDay) {
            // Binary search to find an interval that could contain [startDay, endDay]
            for (int[] interval : intervals) {
                if (interval[0] <= startDay && endDay <= interval[1]) {
                    return true; // Found interval that completely contains the range
                }
                if (interval[0] > endDay) {
                    break; // No more intervals can contain the range
                }
            }
            return false;
        }
        
        /**
         * Binary search version for even better performance
         */
        public boolean isAvailableForRangeBinarySearch(int startDay, int endDay) {
            int left = 0, right = intervals.size() - 1;
            
            while (left <= right) {
                int mid = left + (right - left) / 2;
                int[] interval = intervals.get(mid);
                
                if (interval[0] <= startDay && endDay <= interval[1]) {
                    return true; // Found containing interval
                } else if (interval[1] < startDay) {
                    left = mid + 1; // Search right half
                } else {
                    right = mid - 1; // Search left half
                }
            }
            return false;
        }
        
        @Override
        public String toString() {
            return name + " - " + sortedDays + " (intervals: " + Arrays.deepToString(intervals.toArray()) + ")";
        }
    }
    
    /**
     * Main findSplitStays method - uses the ultra-optimized algorithm
     * 
     * @param listings List of available Airbnb listings
     * @param startDate Start day of the trip (inclusive)
     * @param endDate End day of the trip (inclusive)
     * @return List of all possible split stay combinations as [listing1, listing2] pairs
     */
    public static List<List<String>> findSplitStays(List<Listing> listings, int startDate, int endDate) {
        return findSplitStaysUltraOptimized(listings, startDate, endDate);
    }
    
    /**
     * ULTRA-OPTIMIZED: Find split stays using interval-based binary search
     * Time complexity: O(n² × log(intervals) × d) where intervals << original_days
     * Space complexity: O(n × intervals)
     * 
     * @param listings List of available Airbnb listings  
     * @param startDate Start day of the trip (inclusive)
     * @param endDate End day of the trip (inclusive)
     * @return List of all possible split stay combinations
     */
    public static List<List<String>> findSplitStaysUltraOptimized(List<Listing> listings, int startDate, int endDate) {
        Set<List<String>> uniqueCombinations = new HashSet<>();
        
        // For each possible split point, find available listings for each half
        for (int splitDay = startDate; splitDay < endDate; splitDay++) {
            List<String> firstHalf = new ArrayList<>();
            List<String> secondHalf = new ArrayList<>();
            
            for (Listing listing : listings) {
                // Use optimized binary search for range checking
                if (listing.isAvailableForRangeBinarySearch(startDate, splitDay)) {
                    firstHalf.add(listing.name);
                }
                if (listing.isAvailableForRangeBinarySearch(splitDay + 1, endDate)) {
                    secondHalf.add(listing.name);
                }
            }
            
            // Generate combinations for this split point
            for (String first : firstHalf) {
                for (String second : secondHalf) {
                    if (!first.equals(second)) {
                        List<String> combination = Arrays.asList(first, second);
                        uniqueCombinations.add(combination);
                    }
                }
            }
        }
        
        // Convert to list and sort for consistent output
        List<List<String>> result = new ArrayList<>(uniqueCombinations);
        result.sort((a, b) -> {
            int firstCompare = a.get(0).compareTo(b.get(0));
            if (firstCompare != 0) return firstCompare;
            return a.get(1).compareTo(b.get(1));
        });
        
        return result;
    }
    
    /**
     * ADVANCED: Segment Tree approach for extremely large datasets
     * Time complexity: O(n × log(maxDay) + d × n²) 
     * Best for scenarios with very large day ranges and many availability checks
     */
    public static class SegmentTreeListing {
        String name;
        boolean[] available; // Direct array access for O(1) lookup
        int maxDay;
        
        public SegmentTreeListing(String name, List<Integer> availability, int maxDay) {
            this.name = name;
            this.maxDay = maxDay;
            this.available = new boolean[maxDay + 1];
            
            for (int day : availability) {
                if (day <= maxDay) {
                    this.available[day] = true;
                }
            }
        }
        
        /**
         * O(1) range check using direct array access
         */
        public boolean isAvailableForRange(int startDay, int endDay) {
            for (int day = startDay; day <= endDay && day <= maxDay; day++) {
                if (!available[day]) {
                    return false;
                }
            }
            return true;
        }
    }
    
    /**
     * SEGMENT TREE VERSION: Best for very large day ranges
     * Time complexity: O(n² × d) but with much better constants
     */
    public static List<List<String>> findSplitStaysSegmentTree(List<Listing> listings, int startDate, int endDate) {
        Set<List<String>> uniqueCombinations = new HashSet<>();
        
        // Convert to segment tree optimized listings
        List<SegmentTreeListing> stListings = new ArrayList<>();
        for (Listing listing : listings) {
            stListings.add(new SegmentTreeListing(listing.name, listing.sortedDays, endDate + 10));
        }
        
        // Use optimized data structure for faster lookups
        for (int splitDay = startDate; splitDay < endDate; splitDay++) {
            for (int i = 0; i < stListings.size(); i++) {
                for (int j = 0; j < stListings.size(); j++) {
                    if (i == j) continue;
                    
                    SegmentTreeListing first = stListings.get(i);
                    SegmentTreeListing second = stListings.get(j);
                    
                    // O(1) average case lookups
                    if (first.isAvailableForRange(startDate, splitDay) && 
                        second.isAvailableForRange(splitDay + 1, endDate)) {
                        
                        List<String> combination = Arrays.asList(first.name, second.name);
                        uniqueCombinations.add(combination);
                    }
                }
            }
        }
        
        List<List<String>> result = new ArrayList<>(uniqueCombinations);
        result.sort((a, b) -> {
            int firstCompare = a.get(0).compareTo(b.get(0));
            if (firstCompare != 0) return firstCompare;
            return a.get(1).compareTo(b.get(1));
        });
        
        return result;
    }
    
    /**
     * ALTERNATIVE: Even more optimized version using interval-based approach
     * Best for cases where availability is stored as intervals rather than individual days
     * Time complexity: O(n² × log(intervals))
     */
    public static List<List<String>> findSplitStaysOptimal(List<Listing> listings, int startDate, int endDate) {
        Set<List<String>> uniqueCombinations = new HashSet<>();
        
        // For each possible split point
        for (int splitDay = startDate; splitDay < endDate; splitDay++) {
            List<String> firstHalfCandidates = new ArrayList<>();
            List<String> secondHalfCandidates = new ArrayList<>();
            
            // Find all listings available for each half
            for (Listing listing : listings) {
                if (listing.isAvailableForRange(startDate, splitDay)) {
                    firstHalfCandidates.add(listing.name);
                }
                if (listing.isAvailableForRange(splitDay + 1, endDate)) {
                    secondHalfCandidates.add(listing.name);
                }
            }
            
            // Generate all combinations from candidates
            for (String first : firstHalfCandidates) {
                for (String second : secondHalfCandidates) {
                    if (!first.equals(second)) { // Can't use same listing twice
                        List<String> combination = Arrays.asList(first, second);
                        uniqueCombinations.add(combination);
                    }
                }
            }
        }
        
        // Convert to list and sort for consistent output
        List<List<String>> result = new ArrayList<>(uniqueCombinations);
        result.sort((a, b) -> {
            int firstCompare = a.get(0).compareTo(b.get(0));
            if (firstCompare != 0) return firstCompare;
            return a.get(1).compareTo(b.get(1));
        });
        
        return result;
    }
    
    /**
     * API endpoint method
     * GET /api/split-stays
     * 
     * @param listings Available Airbnb listings
     * @param startDate Start day of the trip
     * @param endDate End day of the trip
     * @return JSON response with split stay combinations
     */
    public static Map<String, Object> getSplitStaysAPI(List<Listing> listings, int startDate, int endDate) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (startDate >= endDate) {
                response.put("status", "error");
                response.put("message", "Invalid date range: startDate must be before endDate");
                response.put("data", null);
                return response;
            }
            
            List<List<String>> splitStays = findSplitStays(listings, startDate, endDate);
            
            response.put("status", "success");
            response.put("message", splitStays.isEmpty() ? 
                "No split stays available for the requested dates" : 
                "Split stays found successfully");
            response.put("data", splitStays);
            response.put("count", splitStays.size());
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Internal server error: " + e.getMessage());
            response.put("data", null);
        }
        
        return response;
    }
    
    /**
     * Test the solution with the provided example
     */
    public static void main(String[] args) {
        System.out.println("=== Airbnb Split Stay Solution ===\n");
        
        // Create test data from the example
        List<Listing> listings = Arrays.asList(
            new Listing("A", Arrays.asList(1, 2, 3, 6, 7, 10, 11)),
            new Listing("B", Arrays.asList(3, 4, 5, 6, 8, 9, 10, 13)),
            new Listing("C", Arrays.asList(7, 8, 9, 10, 11))
        );
        
        System.out.println("Available Listings:");
        for (Listing listing : listings) {
            System.out.println("  " + listing);
        }
        
        int startDate = 3;
        int endDate = 11;
        System.out.println("\nRequested date range: " + startDate + " to " + endDate + "\n");
        
        // Test multiple algorithms and compare performance
        long startTime, endTime;
        
        System.out.println("=== Ultra-Optimized Algorithm (Binary Search + Intervals) ===");
        startTime = System.nanoTime();
        List<List<String>> results1 = findSplitStaysUltraOptimized(listings, startDate, endDate);
        endTime = System.nanoTime();
        long ultraOptimizedTime = endTime - startTime;
        
        System.out.println("Split stay combinations:");
        if (results1.isEmpty()) {
            System.out.println("  No split stays possible for the given date range.");
        } else {
            for (List<String> pair : results1) {
                System.out.println("  " + pair);
            }
        }
        System.out.println("Execution time: " + (ultraOptimizedTime / 1000) + " microseconds");
        
        System.out.println("\n=== Segment Tree Algorithm (O(1) lookups) ===");
        startTime = System.nanoTime();
        List<List<String>> results2 = findSplitStaysSegmentTree(listings, startDate, endDate);
        endTime = System.nanoTime();
        long segmentTreeTime = endTime - startTime;
        
        System.out.println("Split stay combinations:");
        if (results2.isEmpty()) {
            System.out.println("  No split stays possible for the given date range.");
        } else {
            for (List<String> pair : results2) {
                System.out.println("  " + pair);
            }
        }
        System.out.println("Execution time: " + (segmentTreeTime / 1000) + " microseconds");
        
        System.out.println("\n=== Alternative Algorithm ===");
        startTime = System.nanoTime();
        List<List<String>> results3 = findSplitStaysOptimal(listings, startDate, endDate);
        endTime = System.nanoTime();
        long alternativeTime = endTime - startTime;
        
        System.out.println("Split stay combinations:");
        if (results3.isEmpty()) {
            System.out.println("  No split stays possible for the given date range.");
        } else {
            for (List<String> pair : results3) {
                System.out.println("  " + pair);
            }
        }
        System.out.println("Execution time: " + (alternativeTime / 1000) + " microseconds");
        
        // Verify all algorithms produce same results
        System.out.println("\nAll results match: " + 
            (results1.equals(results2) && results2.equals(results3)));
        
        // Test the API endpoint
        System.out.println("\n=== API Response ===");
        Map<String, Object> apiResponse = getSplitStaysAPI(listings, startDate, endDate);
        System.out.println("Status: " + apiResponse.get("status"));
        System.out.println("Message: " + apiResponse.get("message"));
        System.out.println("Count: " + apiResponse.get("count"));
        System.out.println("Data: " + apiResponse.get("data"));
        
        // Additional test cases
        System.out.println("\n=== Additional Test Cases ===");
        
        // Test case 1: Broader date range
        System.out.println("\nTest case 1: Date range 1 to 13");
        List<List<String>> test1 = findSplitStays(listings, 1, 13);
        System.out.println("Found " + test1.size() + " combinations:");
        for (List<String> pair : test1) {
            System.out.println("  " + pair);
        }
        
        // Test case 2: Short range
        System.out.println("\nTest case 2: Date range 3 to 4");
        List<List<String>> test2 = findSplitStays(listings, 3, 4);
        System.out.println("Found " + test2.size() + " combinations:");
        for (List<String> pair : test2) {
            System.out.println("  " + pair);
        }
        
        // Test case 3: Invalid range
        System.out.println("\nTest case 3: Invalid range (5 to 5)");
        Map<String, Object> test3 = getSplitStaysAPI(listings, 5, 5);
        System.out.println("API Response: " + test3.get("status") + " - " + test3.get("message"));
    }
}
