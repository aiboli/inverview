import java.util.*;

class Menu {
    HashMap<String, Integer> map;
    public Menu() {
        // Default constructor
        map = new HashMap<>();
    }

    public double solution(List<List<Object>> menu, String[] order) {
        int fullMask = (1 << order.length) - 1;
        int count = 0;
        for(String item : order) {
            map.put(item.trim(), 1 << count++);
        }
        double[] dp = new double[fullMask + 1];
        Arrays.fill(dp, Double.MAX_VALUE/2);
        dp[0] = 0.0;

        for(int i = 0; i < dp.length; i++) {
            for(List<Object> combo : menu) {
                int current = i;
                double price = (double) combo.get(0);
                String itemsString = String.valueOf(combo.get(1));
                String[] items = itemsString.split(",");
                for(String item : items) {
                    if (map.containsKey(item.trim())) {
                        Integer currentMask = map.get(item.trim());
                        current |= currentMask;
                    }
                }
                dp[current] = Math.min(dp[i] + price, dp[current]);
            }
        }
        // for(int i = 0; i < dp.length; i++) {
        //     System.out.println(dp[i]);
        // }
        // your implementation here
        return dp[dp.length - 1];
    }
}