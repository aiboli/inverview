
import java.util.*;

class GuessNumber {
    private final String targetNumber;

    public GuessNumber(String targetNumber) {
        this.targetNumber = targetNumber;
    }

    public int checkResult(String guessNumber) {
        // returns number of digit on the correct position.
        char[] guess = guessNumber.toCharArray();
        char[] target = this.targetNumber.toCharArray();
        int count = 0;
        for (int i = 0; i < guess.length; i++) {
            if (guess[i] == target[i]) {
                count++;
            }
        }
        return count;
    }

    public String guessNumber(String startNumber) {
        // start implementation
        int startCount = checkResult(startNumber);
        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        q.add(startNumber);
        while(!q.isEmpty()) {
            String current = q.poll();
            System.out.println("Current guess: " + current);
            int currentCount = checkResult(current);
            if (currentCount == targetNumber.length()) {
                return current;
            }
            if (currentCount == startCount) {
                System.out.println("Current count: " + currentCount);
                for(int i = 0; i < startNumber.length(); i++) {
                    char[] chars = current.toCharArray();
                    for(int j = 1; j <= 10; j++) {
                        chars[i] = (char) ((chars[i] + j - '0')%10 + '0');
                        String next = new String(chars);
                        if (checkResult(next) < startCount) {
                            break;
                        }
                        if (!visited.contains(next)) {
                            q.add(next);
                            visited.add(next);
                        }
                    }
                }
            } else if (currentCount > startCount) {
                startCount = currentCount;
                q.add(current);
                visited.add(current);   
            }
            // Generate next guesses and add to queue
        }
        return ""; // Should never reach here
    }
}