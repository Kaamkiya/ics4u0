public class Raycaster {
    public class Rayinfo extends Vector {
        public final double dist;

        public Rayinfo(double endX, double endY, double dist) {
            super(endX, endY);
            this.dist = dist;
        }
    }

    private final int[][] map;

    public Raycaster(int[][] map) {
        this.map = map;
    }

    public /* TODO: make private */ Rayinfo castSingleRay(double startX, double startY, double startDir) {
        double rayx = startX;
        double rayy = startY;
        double dx = Math.sin(Math.toRadians(startDir)); // the change in x value per "step"
        double dy = Math.cos(Math.toRadians(startDir)); // the change in y value per "step"

        while (!Game.pointInWall(rayx, rayy)) {
            rayx += dx;
            rayy += dy;
        }

        return new Rayinfo(
            rayx,
            rayy,
            Math.sqrt(Math.pow(rayx-startX, 2) + Math.pow(rayy-startY, 2))
        );
    }
}
