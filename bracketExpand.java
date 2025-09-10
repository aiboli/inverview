// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;

class HelloWorld
{
    public static void main(String[] args) {
        System.out.println("Welcome to Online IDE!! Happy Coding :)");
        String bracketQuesitons = "abc{Jan,Feb,Mar}test";
        String bracketQuesitonsEmpty = "abc{}test";
        String bracketQuesitonsMatch = "abc{.,Feb,Mar}test{Monday,Tuesday}";
        List<String> result = bracketExpand(bracketQuesitonsMatch);
        disPlayResult(result);
    }
    
    public static List<String> bracketExpand(String input) {
        List<String> result = new LinkedList<>();
        List<List<String>> combination = new LinkedList<>();
        List<String> text = new LinkedList<>();
        char[] chars = input.toCharArray();
        StringBuilder sb = new StringBuilder();
        int startIndex = -1;
        int start = 0;
        while(start < chars.length) {
            if (chars[start] == '{') {
                text.add(sb.toString());
                combination.add(text);
                text = new LinkedList<>();
                sb = new StringBuilder();
                startIndex = start;
            } else if (chars[start] == '}') {
                if (startIndex != -1) {
                    if (startIndex == start - 1) {
                        text.add("{}");
                        combination.add(text);
                        text = new LinkedList<>();
                        startIndex = -1;
                    } else {
                        String[] stringArray = input.substring(startIndex + 1, start).split(",");
                        List<String> stringList = Arrays.asList(stringArray);
                        combination.add(stringList);
                    }
                    sb = new StringBuilder();
                } else {
                    sb.append(chars[start]);
                }
            }  else {
                sb.append(chars[start]);
            }
            start++;
        }
        if (sb.length() != 0) {
            List<String> temp_list = new LinkedList<>();
            temp_list.add(sb.toString());
            combination.add(temp_list);
        }
        generateStrings(combination, result, new StringBuilder(), 0);
        return result;
    }
    
    public static void disPlayResult(List<String> result) {
        for(String s : result) {
            System.out.println(s);
        }
    }
    
    private static void generateStrings(List<List<String>> list, List<String> result, StringBuilder sb, int index) {
        if (index >= list.size()) {
            result.add(sb.toString());
            return;
        }
        List<String> temp = list.get(index);
        for(String s : temp) {
            sb.append(s);
            generateStrings(list, result, sb, index + 1);
            sb.delete(sb.length() - s.length(), sb.length());
        }
    }
}