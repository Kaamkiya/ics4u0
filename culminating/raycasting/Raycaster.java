public class Raycaster {
    public static class Rayinfo extends Vector {
        private final double dist;

        public Rayinfo(double endX, double endY, double dist) {
            super(endX, endY);
            this.dist = dist;
        }

        public double getDist() {
            return dist;
        }
    }

    private final CollisionDetector cd;

    public Raycaster(CollisionDetector cd) {
        this.cd = cd;
    }

    public /* TODO: make private */ Rayinfo castSingleRay(Vector start, double startDir) {
        Vector ray = start;
        Vector displacement = new Vector(
            Math.sin(Math.toRadians(startDir)),
            Math.cos(Math.toRadians(startDir))
        );

        while (!cd.pointInWall(ray)) {
            ray = ray.add(displacement);
        }

        return new Rayinfo(
            ray.getX(),
            ray.getY(),
            Math.sqrt(Math.pow(ray.getX()-start.getX(), 2) + Math.pow(ray.getY()-start.getY(), 2))
        );
    }
}
