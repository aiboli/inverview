import java.util.*;

public class PrintPathMaze {

    static class Point {
        public int x;
        public int y;
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        int[][] maze = {
            {0, 0, 0, 0},
            {0, 1, 0, 1},
            {0, 0, 0, 0},
            {1, 0, 1, 0}
        };

        int[][] maze2 = {
            {0, 1, 0, 0},
            {0, 1, 0, 1},
            {0, 0, 0, 0},
            {1, 0, 1, 0}
        };

        int[][] maze3 = {
            {0, 0, 1, 0},
            {1, 0, 1, 0},
            {0, 0, 0, 1},
            {0, 1, 0, 0}
        };

        int[][] maze4 = {
            {0, 0, 0, 1},
            {1, 1, 0, 0},
            {0, 0, 1, 0},
            {0, 1, 0, 0}
        };

        // start the algorithm
        Queue<int[]> q = new LinkedList<>();
        Map<String, String> map = new HashMap<>();
        int[][] direction = {{1, 0}, {0, 1}, {1, 1}, {-1, 1}, {1, -1}, {-1, -1},{-1, 0}, {0, -1}};
        boolean[][] visited = new boolean[maze.length][maze[0].length];

        q.add(new int[]{0, 0});
        visited[0][0] = true;
        int count = 1;
        while(!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] current = q.poll();
                Point prev = new Point(current[0], current[1]);
                String prevString = "(" + prev.x + "," + prev.y + ")";
                for(int j = 0; j < direction.length; j++) {
                    int x_new = prev.x + direction[j][0];
                    int y_new = prev.y + direction[j][1];
                    if (isValid(x_new, y_new, maze) && !visited[y_new][x_new]) {
                        visited[y_new][x_new] = true;
                        Point next = new Point(x_new, y_new);
                        String nextString = "(" + next.x + "," + next.y + ")";
                        System.out.println("-------------------------------------");
                        System.out.println("next: " + nextString);
                        System.out.println("prev: " + prevString);
                        System.out.println("-------------------------------------");
                        map.put(nextString, prevString);

                        if (next.x == maze[0].length - 1 && next.y == maze.length - 1) {
                            // print path
                            List<String> path = new ArrayList<>();
                            String currString = nextString;
                            path.add(currString);
                            while(currString != null) {
                                String p1 = map.get(currString);
                                path.add(p1);
                                currString = p1;
                            }
                            Collections.reverse(path);
                            System.out.println("Path:");
                            for (String p : path) {
                                System.out.println(p);
                            }
                            ++count;
                            System.out.println("total map size: " + map.size());
                            return;
                        }
                        q.add(new int[]{x_new, y_new});
                    }
                }
            }
            count++;
        }
        return;

    }

    private static boolean isValid(int x, int y, int[][] maze) {
        return !(x < 0 || y < 0 || x >= maze[0].length || y >= maze.length || maze[y][x] == 1);
    }

}