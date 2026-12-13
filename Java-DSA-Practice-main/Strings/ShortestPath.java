public class ShortestPath {

    public static double shortestDistance(String path) {
        int x = 0, y = 0;
        for (char direction : path.toCharArray()) {
            if (direction == 'N') y++;
            else if (direction == 'S') y--;
            else if (direction == 'E') x++;
            else if (direction == 'W') x--;
            else throw new IllegalArgumentException("Use N, S, E or W.");
        }
        return Math.sqrt((double) x * x + (double) y * y);
    }

    public static void main(String[] args) {
        String path = "SSSNEEEW";
        System.out.println(shortestDistance(path));
    }
}
