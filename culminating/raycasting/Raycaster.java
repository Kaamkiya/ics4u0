public class Raycaster {
    public class Rayinfo extends Vector {
        private final double dist;

        public Rayinfo(double endX, double endY, double dist) {
            super(endX, endY);
            this.dist = dist;
        }

        public double getDist() { return dist; }
    }

    private final int[][] map;
    private final CollisionDetector cd;

    public Raycaster(int[][] map, CollisionDetector cd) {
        this.map = map;
        this.cd = cd;
    }

    public /* TODO: make private */ Rayinfo castSingleRay(double startX, double startY, double startDir) {
        double rayx = startX;
        double rayy = startY;
        double dx = Math.sin(Math.toRadians(startDir)); // the change in x value per "step"
        double dy = Math.cos(Math.toRadians(startDir)); // the change in y value per "step"

        while (!cd.pointInWall(new Vector(rayx, rayy))) {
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
