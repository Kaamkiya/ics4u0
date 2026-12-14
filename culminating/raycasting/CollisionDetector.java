public class CollisionDetector {
    private final int[][] map;
    private final Ghost[] ghosts;

    public CollisionDetector(int[][] map, Ghost ...ghosts) {
        this.map = map;
        this.ghosts = ghosts;
    }

    public boolean pointInWall(Vector v) {
        for (int[] rect : map) {
            if (pointInRect(v.getX(), v.getY(), rect[0], rect[1], rect[2], rect[3])) return true;
        }
        return false;
    }

    public boolean pointInGhost(Vector v) {
        for (Ghost g : ghosts) {
            if (pointInCircle(v.getX(), v.getY(), g.getPos().getX(), g.getPos().getY(), 4)) return true;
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

    private static boolean pointInCircle(double x, double y, double cx, double cy, double cr) {
        return (
            Math.sqrt(Math.pow(cx-x, 2) + Math.pow(cy-y, 2)) < cr
        );
    }
}
