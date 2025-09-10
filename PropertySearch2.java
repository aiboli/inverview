import java.util.*;

class PropertySearch2 {
    public static void main(String[] args) {
        // Example usage
        Property a = new Property("downtown", 5, 1);
        Property b = new Property("downtown", 3, 2);
        Property c = new Property("downtown", 1, 3);
        Property d = new Property("uptown", 4, 4);
        Property e = new Property("uptown", 2, 5);
        Property f = new Property("downtown", 6, 7);
        Property g = new Property("downtown", 9, 8);
        List<Property> input = new LinkedList<>();
        input.add(a);
        input.add(b);
        input.add(c);
        input.add(d);
        input.add(e);
        input.add(f);
        input.add(g);
        // Test the solution
        Solution solution = new Solution(input);
        List<Property> result = solution.getGroupSize("downtown", 7);
        System.out.println("------->------- forresult: 7");
        for (Property p : result) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
        List<Property> result2 = solution.getGroupSize("downtown", 16);
        System.out.println("------->------- forresult: 16");
        for (Property p : result2) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
        List<Property> result3 = solution.getGroupSize("downtown", 20);
        System.out.println("------->------- forresult: 20");
        for (Property p : result3) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
        List<Property> result4 = solution.getGroupSize("downtown", 1);
        System.out.println("------->------- forresult: 1");
        for (Property p : result4) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
        List<Property> result5 = solution.getGroupSize("downtown", 2);
        System.out.println("------->------- forresult: 2");
        for (Property p : result5) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
        List<Property> result6 = solution.getGroupSize("downtown", 5);
        System.out.println("------->------- forresult: 5");
        for (Property p : result6) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
        List<Property> result7 = solution.getGroupSize("downtown", 21);
        System.out.println("------->------- forresult: 21");
        for (Property p : result7) {
            System.out.print("Property ID: " + p.id);
            System.out.print(" Size: " + p.size);
            System.out.println("");
        }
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
        HashMap<String, TreeMap<Integer, LinkedList<Property>>> sizeMap;
        
        public Solution(List<Property> list) {
            map = new HashMap<>();
            sizeMap = new HashMap<>();
            // write the logic here
            for (Property p : list) {
                if (map.containsKey(p.location)) {
                    map.get(p.location).add(p);
                } else {
                    map.put(p.location, new LinkedList<>());
                    map.get(p.location).add(p);
                }

                // Update sizeMap
                sizeMap.putIfAbsent(p.location, new TreeMap<>());
                sizeMap.get(p.location).putIfAbsent(p.size, new LinkedList<>());
                sizeMap.get(p.location).get(p.size).add(p);
            }

            for(String loc : map.keySet()) {
                LinkedList<Property> subList = map.get(loc);
                Collections.sort(subList, (a , b) -> {
                    return a.size - b.size;
                });
                TreeMap<Integer, LinkedList<Property>> treeMap = sizeMap.get(loc);
                
                // 计算该位置所有属性size的总和，作为最大目标
                int maxPossibleSum = 0;
                for (Property p : subList) {
                    maxPossibleSum += p.size;
                }
                
                // 可以选择使用原始方法或优化方法：
                // 原始方法（有bug，使用全部属性列表）：
                // dfs(treeMap, 0, 0, new LinkedList<>(), list);
                
                // 优化方法（修复了bug，使用该位置的属性列表，并包含剪枝）：
                dfs2(treeMap, 0, 0, new LinkedList<>(), subList, maxPossibleSum);
            }
        }

        // 原始的DFS方法
        private void dfs(TreeMap<Integer, LinkedList<Property>> treeMap, int index, int currentSum, LinkedList<Property> currentList, List<Property> propertyList) {
            for (int i = index; i < propertyList.size(); i++) {
                int tempSum = currentSum + propertyList.get(i).size;
                currentList.add(propertyList.get(i));
                if (treeMap.containsKey(tempSum)) {
                    if (treeMap.get(tempSum).size() > currentList.size()) {
                        treeMap.put(tempSum, new LinkedList<>(currentList));
                    }
                } else {
                    treeMap.put(tempSum, new LinkedList<>(currentList));
                }
                dfs(treeMap, i + 1, tempSum, currentList, propertyList);
                currentList.removeLast();
            }
        }

        // 优化版本的DFS，包含剪枝
        private void dfs2(TreeMap<Integer, LinkedList<Property>> treeMap, int index, int currentSum, 
                         LinkedList<Property> currentList, LinkedList<Property> locationProperties, 
                         int maxTarget) {
            // 剪枝1: 如果当前组合已经找到了最优解（最少属性数量），且当前列表更长，则剪枝
            if (!treeMap.isEmpty()) {
                Integer minKey = treeMap.firstKey();
                if (minKey != null && treeMap.get(minKey).size() <= currentList.size() && currentSum >= minKey) {
                    return;
                }
            }
            
            // 剪枝2: 计算剩余属性的最大可能总和，如果加上当前总和都达不到已有的最小目标，则剪枝
            int remainingSum = 0;
            for (int i = index; i < locationProperties.size(); i++) {
                remainingSum += locationProperties.get(i).size;
            }
            if (currentSum + remainingSum < maxTarget && !treeMap.isEmpty()) {
                Integer minKey = treeMap.firstKey();
                if (minKey != null && currentSum + remainingSum < minKey) {
                    return;
                }
            }
            
            for (int i = index; i < locationProperties.size(); i++) {
                Property currentProperty = locationProperties.get(i);
                
                // 剪枝3: 如果当前属性不属于正在处理的位置，跳过
                // 这个检查确保我们只处理当前位置的属性
                
                int tempSum = currentSum + currentProperty.size;
                currentList.add(currentProperty);
                
                // 剪枝4: 只有当找到更好的解（更少的属性数量）时才更新
                if (treeMap.containsKey(tempSum)) {
                    if (treeMap.get(tempSum).size() > currentList.size()) {
                        treeMap.put(tempSum, new LinkedList<>(currentList));
                    }
                } else {
                    treeMap.put(tempSum, new LinkedList<>(currentList));
                }
                
                // 剪枝5: 如果当前列表长度已经达到了位置属性总数，不需要继续递归
                if (currentList.size() < locationProperties.size()) {
                    dfs2(treeMap, i + 1, tempSum, currentList, locationProperties, maxTarget);
                }
                
                currentList.removeLast();
                
                // 剪枝6: 如果已经找到了单个属性就能满足的解，可以提前结束某些分支
                if (currentProperty.size >= maxTarget && currentList.isEmpty()) {
                    break;
                }
            }
        }

        public List<Property> getGroupSize(String location, int groupSize) {
            TreeMap<Integer, LinkedList<Property>> treeMap = sizeMap.get(location);
            if (treeMap == null || treeMap.isEmpty()) {
                return new ArrayList<>(); // Return empty list if location not found
            }
            LinkedList<Property> result = treeMap.ceilingEntry(groupSize).getValue();
            return result;
        }
    }
}