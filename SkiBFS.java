import java.util.*;

public class SkiBFS {
    
    public int maxScore(String[][] travel, String[][] point) {
        // 构建图的邻接表
        Map<String, List<Edge>> graph = new HashMap<>();
        // 构建点奖励映射
        Map<String, Integer> rewards = new HashMap<>();
        
        // 处理点奖励
        for (String[] p : point) {
            rewards.put(p[0], Integer.parseInt(p[1]));
        }
        
        // 构建图
        for (String[] t : travel) {
            String from = t[0];
            int cost = Integer.parseInt(t[1]);
            String to = t[2];
            
            graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, cost));
        }
        
        // 使用BFS + 记忆化搜索找最大得分
        return bfsMaxScore(graph, rewards);
    }
    
    private int bfsMaxScore(Map<String, List<Edge>> graph, Map<String, Integer> rewards) {
        // BFS队列，存储状态：(当前节点, 当前总得分)
        Queue<State> queue = new LinkedList<>();
        // 记忆化：存储到达每个节点的最大得分
        Map<String, Integer> maxScoreToNode = new HashMap<>();
        
        // 起始状态
        int startReward = rewards.getOrDefault("start", 0);
        queue.offer(new State("start", startReward));
        maxScoreToNode.put("start", startReward);
        
        int maxEndScore = Integer.MIN_VALUE;
        
        while (!queue.isEmpty()) {
            State current = queue.poll();
            String currentNode = current.node;
            int currentScore = current.score;
            
            // 如果是终点，更新最大得分
            if (currentNode.startsWith("END")) {
                maxEndScore = Math.max(maxEndScore, currentScore);
                continue;
            }
            
            // 如果当前节点没有出边，跳过
            if (!graph.containsKey(currentNode)) {
                continue;
            }
            
            // 遍历所有邻接节点
            for (Edge edge : graph.get(currentNode)) {
                String nextNode = edge.to;
                int nextReward = rewards.getOrDefault(nextNode, 0);
                int nextScore = currentScore + nextReward - edge.cost;
                
                // 剪枝：如果到达nextNode的得分不是更优的，则跳过
                if (maxScoreToNode.containsKey(nextNode) && 
                    maxScoreToNode.get(nextNode) >= nextScore) {
                    continue;
                }
                
                // 更新到达nextNode的最大得分
                maxScoreToNode.put(nextNode, nextScore);
                queue.offer(new State(nextNode, nextScore));
            }
        }
        
        return maxEndScore == Integer.MIN_VALUE ? 0 : maxEndScore;
    }
    
    // 状态类，用于BFS
    class State {
        String node;
        int score;
        
        State(String node, int score) {
            this.node = node;
            this.score = score;
        }
    }
    
    // 边的内部类
    class Edge {
        String to;
        int cost;
        
        Edge(String to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }
    
    // 测试方法
    public static void main(String[] args) {
        SkiBFS ski = new SkiBFS();
        
        // 简单测试用例
        System.out.println("=== BFS简单测试用例 ===");
        testSimpleCase(ski);
        
        // 复杂测试用例
        System.out.println("\n=== BFS复杂测试用例 ===");
        testComplexCase(ski);
        
        // 多终点测试用例
        System.out.println("\n=== BFS多终点测试用例 ===");
        testMultipleEnds(ski);
        
        // 负奖励测试用例
        System.out.println("\n=== BFS负奖励测试用例 ===");
        testNegativeRewards(ski);
        
        // 复杂DAG测试用例
        System.out.println("\n=== BFS有向无环图复杂路径测试 ===");
        testComplexDAG(ski);

        // 延迟奖励测试用例
        System.out.println("\n=== BFS延迟奖励测试用例 ===");
        testLateRewards(ski);
    }
    
    private static void testSimpleCase(SkiBFS ski) {
        String[][] travel = {
            {"start", "3", "A"},
            {"A", "4", "B"},
            {"B", "5", "END1"}
        };
        
        String[][] point = {
            {"A", "5"},
            {"B", "6"},
            {"END1", "3"}
        };
        
        int result = ski.maxScore(travel, point);
        System.out.println("BFS简单路径得分: " + result);
        System.out.println("预期: start(0) + A(5) + B(6) + END1(3) - 3 - 4 - 5 = 2");
    }
    
    private static void testComplexCase(SkiBFS ski) {
        String[][] travel = {
            {"start", "2", "A"},
            {"start", "5", "B"},
            {"A", "3", "C"},
            {"A", "1", "D"},
            {"B", "2", "C"},
            {"B", "4", "E"},
            {"C", "2", "END1"},
            {"D", "1", "END2"},
            {"E", "3", "END1"},
            {"E", "1", "END3"}
        };
        
        String[][] point = {
            {"start", "0"},
            {"A", "10"},
            {"B", "5"},
            {"C", "8"},
            {"D", "15"},
            {"E", "3"},
            {"END1", "20"},
            {"END2", "25"},
            {"END3", "12"}
        };
        
        int result = ski.maxScore(travel, point);
        System.out.println("BFS复杂图得分: " + result);
        System.out.println("可能的最佳路径分析:");
        System.out.println("  路径1: start -> A -> D -> END2 = 0+10+15+25-2-1-1 = 46");
        System.out.println("  路径2: start -> A -> C -> END1 = 0+10+8+20-2-3-2 = 31");
        System.out.println("  路径3: start -> B -> E -> END3 = 0+5+3+12-5-4-1 = 10");
    }
    
    private static void testMultipleEnds(SkiBFS ski) {
        String[][] travel = {
            {"start", "1", "A"},
            {"A", "2", "B"},
            {"A", "3", "C"},
            {"B", "1", "END1"},
            {"B", "2", "END2"},
            {"C", "1", "END3"},
            {"C", "4", "END4"}
        };
        
        String[][] point = {
            {"A", "5"},
            {"B", "3"},
            {"C", "7"},
            {"END1", "10"},
            {"END2", "15"},
            {"END3", "8"},
            {"END4", "20"}
        };
        
        int result = ski.maxScore(travel, point);
        System.out.println("BFS多终点得分: " + result);
        System.out.println("路径分析:");
        System.out.println("  A->C->END4: 0+5+7+20-1-3-4 = 24");
        System.out.println("  A->B->END2: 0+5+3+15-1-2-2 = 18");
    }
    
    private static void testNegativeRewards(SkiBFS ski) {
        String[][] travel = {
            {"start", "1", "A"},
            {"A", "2", "B"},
            {"A", "5", "C"},
            {"B", "3", "END1"},
            {"C", "1", "END2"}
        };
        
        String[][] point = {
            {"A", "-2"},
            {"B", "-5"},
            {"C", "10"},
            {"END1", "15"},
            {"END2", "8"}
        };
        
        int result = ski.maxScore(travel, point);
        System.out.println("BFS负奖励得分: " + result);
        System.out.println("路径分析:");
        System.out.println("  A->C->END2: 0+(-2)+10+8-1-5-1 = 9");
        System.out.println("  A->B->END1: 0+(-2)+(-5)+15-1-2-3 = 2");
    }
    
    private static void testComplexDAG(SkiBFS ski) {
        String[][] travel = {
            {"start", "1", "A1"},
            {"start", "2", "A2"},
            {"A1", "1", "B1"},
            {"A1", "3", "B2"},
            {"A2", "2", "B1"},
            {"A2", "1", "B3"},
            {"B1", "2", "C1"},
            {"B1", "4", "C2"},
            {"B2", "1", "C2"},
            {"B2", "3", "C3"},
            {"B3", "2", "C3"},
            {"C1", "1", "END1"},
            {"C1", "2", "END2"},
            {"C2", "1", "END2"},
            {"C2", "3", "END3"},
            {"C3", "2", "END3"},
            {"C3", "1", "END4"}
        };
        
        String[][] point = {
            {"A1", "8"},
            {"A2", "5"},
            {"B1", "12"},
            {"B2", "6"},
            {"B3", "9"},
            {"C1", "15"},
            {"C2", "10"},
            {"C3", "14"},
            {"END1", "25"},
            {"END2", "20"},
            {"END3", "18"},
            {"END4", "30"}
        };
        
        int result = ski.maxScore(travel, point);
        System.out.println("BFS复杂DAG得分: " + result);
        System.out.println("这是一个有多层选择的复杂图，BFS算法会找到最优路径");
    }

    private static void testLateRewards(SkiBFS ski) {
        String[][] travel = {
            {"start", "3", "A"},
            {"A", "6", "B"},
            {"B", "10", "D"},
            {"D", "2", "E"},
            {"E", "1", "END"},
            {"A", "1", "C"},
            {"C", "2", "END"}
        };
        
        String[][] point = {
            {"A", "4"},
            {"B", "1"},
            {"C", "8"},
            {"D", "2"},
            {"E", "100"},
            {"END", "10"}
        };
        
        int result = ski.maxScore(travel, point);
        System.out.println("BFS延迟选择 " + result);
        System.out.println("最佳答案应该是：95");
    }
}