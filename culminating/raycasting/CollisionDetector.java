public class CollisionDetector {
    private final int[][] map;

    public CollisionDetector(int[][] map) {
        this.map = map;
    }

    public boolean pointInWall(Vector v) {
        for (int[] rect : map) {
            if (pointInRect(v.getX(), v.getY(), rect[0], rect[1], rect[2], rect[3])) return true;
        }
        return false;
    }

    private static boolean pointInRect(double x, double y, double rx, double ry, double rw, double rh) {
        return (
            x >= rx &&
            x <= (rx+rw) &&
            y >= ry &&
            y <= (ry+rh)
        );
    }
}
