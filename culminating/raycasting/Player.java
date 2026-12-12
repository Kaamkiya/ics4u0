public class Player {
    private Vector pos;
    private double dir; // direction in degrees

    private CollisionDetector cd;

    public Player(double x, double y, double dir, CollisionDetector cd) {
        this.pos = new Vector(x, y);
        this.dir = dir;
        this.cd = cd;
    }

    public void tryStep(int size) {
        step(size);
        if (cd.pointInWall(pos)) {
            step(-size);
        }
    }

    private void step(int size) {
        pos = pos.add(new Vector(
            size*Math.sin(Math.toRadians(dir)),
            size*Math.cos(Math.toRadians(dir))
        ));
    }

    public void turn(double deg) {
        dir += deg;
    }

    public double getDir() {
        return dir;
    }

    public Vector getPos() {
        return pos;
    }
}
