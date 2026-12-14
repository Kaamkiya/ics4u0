public class Raycaster {
    public static class Rayinfo extends Vector {
        private final double dist;
        private final double dir;
        private final boolean isTouchingGhost;

        public Rayinfo(double endX, double endY, double dist, double dir, boolean ghost) {
            super(endX, endY);
            this.dist = dist;
            this.dir = dir;
            this.isTouchingGhost = ghost;
        }

        public double getDist() {
            return dist;
        }

        public double getDir() {
            return dir;
        }

        public boolean touchingGhost() {
            return isTouchingGhost;
        }
    }

    private final CollisionDetector cd;

    public Raycaster(CollisionDetector cd) {
        this.cd = cd;
    }

    public Rayinfo[] castRays(Vector start, double startDir) {
        double rayDir = startDir - Game.FOV/2.0; // where to start casting rays from
        int numRays = 600/Game.RESOLUTION; // the total amount of rays to cast
        Rayinfo[] rays = new Rayinfo[numRays];

        for (int i = 0; i < numRays; i++) {
            rays[i] = castSingleRay(start, rayDir);
            rayDir += (double)Game.FOV/numRays;
        }

        return rays;
    }

    private Rayinfo castSingleRay(Vector start, double dir) {
        Vector ray = start;
        Vector displacement = new Vector(
            Math.sin(Math.toRadians(dir)),
            Math.cos(Math.toRadians(dir))
        );

        while (!cd.pointInWall(ray) && !cd.pointInGhost(ray)) {
            ray = ray.add(displacement);
        }

        boolean isTouchingGhost = cd.pointInGhost(ray);

        return new Rayinfo(
            ray.getX(),
            ray.getY(),
            Math.sqrt(Math.pow(ray.getX()-start.getX(), 2) + Math.pow(ray.getY()-start.getY(), 2)),
            dir,
            isTouchingGhost
        );
    }
}
