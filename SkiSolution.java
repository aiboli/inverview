import java.util.*;

class SkiSolution {
    public static void main(String[] args) {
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

        System.out.println(findMaxScore(travel, point));

         String[][] travel2 = {
            {"start", "3", "A"},
            {"A", "6", "B"},
            {"B", "10", "D"},
            {"D", "2", "E"},
            {"E", "1", "END"},
            {"A", "1", "C"},
            {"C", "2", "END"}
        };
        
        String[][] point2 = {
            {"A", "4"},
            {"B", "1"},
            {"C", "8"},
            {"D", "2"},
            {"E", "100"},
            {"END", "10"}
        };

        System.out.println(findMaxScore(travel2, point2));
    }

    static class Edge {
        public String to;
        public Integer cost;
        public Edge(String to, Integer cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    static class State {
        public String node;
        public Integer currentScore;
        public State (String node, Integer score) {
            this.node = node;
            this.currentScore = score;
        }
    }

    public static int findMaxScore(String[][] travel, String[][] scores) {
        Map<String, List<Edge>> graph = new HashMap<>();
        Map<String, Integer> scoreMap = new HashMap<>();
        for(int i = 0; i < travel.length; i++) {
            String start = travel[i][0];
            Edge edge = new Edge(travel[i][2], (Integer) Integer.parseInt(travel[i][1]));
            if (graph.containsKey(start)) {
                graph.get(start).add(edge);
            } else {
                graph.put(start, new LinkedList<>());
                graph.get(start).add(edge);
            }
        }

        for(String[] score : scores) {
            scoreMap.put(score[0], (Integer) Integer.parseInt(score[1]));
        }
        
        Queue<State> queue = new LinkedList<>();

        Map<String, Integer> maxScoreMap = new HashMap<>();
        queue.add(new State("start", 0));
        int maxScore = Integer.MIN_VALUE;
        while(!queue.isEmpty()) {
            State current = queue.poll();
            String node = current.node;
            Integer currentScore = current.currentScore;
            if (node.startsWith("END")) {
                maxScore = Math.max(maxScore, currentScore);
                continue;
            }
            if (!graph.containsKey(node)) {
                continue;
            }
            for (Edge edge : graph.get(node)) {
                String next = edge.to;
                Integer cost = edge.cost;
                
                int tempScore = currentScore + scoreMap.get(next) - cost;
                if (maxScoreMap.containsKey(next) && tempScore <= maxScoreMap.get(next)) {
                    continue;
                }

                maxScoreMap.put(next, tempScore);
                queue.add(new State(next, tempScore));
            }
        }
        // 实现BFS算法来计算最大得分
        // 这里需要实现具体的逻辑
        return maxScore; // 返回一个示例值
    }    
}