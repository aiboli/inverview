// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;

class Item
{
    public static void main(String[] args) {
        String[][] components = {
            {"A"},
            {"D"},
            {"F"}
        };
        Map<String, Integer> indegree= new HashMap<>();
        Map<String, LinkedList<String>> link = new HashMap<>();
        Queue<String> q = new LinkedList<>();
        LinkedList<String> list = new LinkedList<String>();
        
        for(String[] component: components) {
            if (component.length == 1) {
                q.add(component[0]);
            } else {
                String cur = component[0];
                String dep = component[1];
                if (link.containsKey(cur)) {
                    link.get(cur).add(dep);
                } else {
                    link.put(cur, new LinkedList<>());
                    link.get(cur).add(dep);
                }
                if (indegree.containsKey(cur)) {
                    map.put(cur, indegree.getOrDefault(cur, 0) + 1);
                }
            }
        }

        while(!q.isEmpty()) {
            String cur = q.poll();
            list.add(cur);
            LinkedList<String> tempList = new LinkedList<>();
            for(String item : tempList) {
                int ind = indegree.get(item);
                if (ind - 1 == 0) {
                    q.add(item);
                    indegree.remove(item);
                } else {
                    indegree.put(item, indegree.get(item) - 1);
                }
            }
        }

        for(String item : list) {
            System.out.println("Item: " + item);
        }
    }
}