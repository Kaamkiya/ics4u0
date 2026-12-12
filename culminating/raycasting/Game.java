import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Game extends JPanel implements ActionListener, KeyListener {
    private final Timer timer;
    private final Raycaster rc;

    private static int[][] map = {
        // BORDER (REQUIRED)
        {0, 0, 600, 10}, // top boundary
        {0, 0, 10, 500}, // left boundary
        {590, 0, 10, 500}, // right boundary
        {0, 490, 600, 10}, // bottom boundary

        // OBSTACLES
        {200, 200, 16, 8},
        {150, 400, 19, 17},
        {400, 70, 23, 14},
    };

    private static final int FOV = 60;
    private static final int RESOLUTION = 2; // must be a number that divides the width of the screen
    private double px = 300; // player x
    private double py = 300; // player y
    private double pd = 0; // player direction (degrees)

    public Game() {
        setBackground(new Color(0x1e1e2e));
        setFocusable(true);

        addKeyListener(this);

        timer = new Timer(17, this);
        timer.start();

        rc = new Raycaster(map);
    }

    // TODO: separate rendering from calculations
    public void paint(Graphics g) {
        super.paint(g);
        //paintDebugMode(g);
        paintPlayingMode(g);
    }

    public void paintDebugMode(Graphics g) {
        g.setColor(new Color(0xa6e3a1));
        for (int i = 0; i < map.length; i++) {
            g.fillRect(map[i][0], map[i][1], map[i][2], map[i][3]);
        }

        double rayDir = pd - FOV/2.0; // where to start casting rays from
        int numRays = 600/RESOLUTION; // the total amount of rays to cast
        for (int i = 0; i < numRays; i++) {
            Raycaster.Rayinfo info = rc.castSingleRay(px, py, rayDir);

            // For debugging: show each ray, instead of the 3d perspective
            g.setColor(new Color(0x89b4fa));
            g.drawLine((int)px, (int)py, (int)info.x, (int)info.y); // show the ray on the map

            rayDir += (double)FOV/numRays;
        }
    }

    public void paintPlayingMode(Graphics g) {
        double rayDir = pd - FOV/2.0; // where to start casting rays from
        int numRays = 600/RESOLUTION; // the total amount of rays to cast
        double displayX = RESOLUTION/2.0; // the x position at which the ray should be drawn on the screen

        for (int i = 0; i < numRays; i++) {
            double rawDist = rc.castSingleRay(px, py, rayDir).dist;
            double dist = rawDist * Math.cos(Math.toRadians(rayDir - pd)); // correct for fisheye effect
            double wallHeight = 6000/dist; // calculate wall height

            double darknessFactor = 1.0 / (1.0 + dist * 0.01); // TODO: understand this (desmos)
            g.setColor(new Color(
                (int)(darknessFactor*0x89),
                (int)(darknessFactor*0xb4),
                (int)(darknessFactor*0xfa)
            ));
            g.drawLine((int)displayX, (int)(300-wallHeight), (int)displayX, (int)(300+wallHeight)); // show the wall

            rayDir += (double)FOV/numRays;
            displayX += RESOLUTION;
        }
    }

    public static boolean pointInWall(double x, double y) {
        for (int[] rect : map) {
            if (pointInRect(x, y, rect[0], rect[1], rect[2], rect[3])) return true;
        }
        return false;
    }

    // TODO: move to separate class
    public static boolean pointInRect(double x, double y, double rx, double ry, double rw, double rh) {
        return (
            x >= rx &&
            x <= (rx+rw) &&
            y >= ry &&
            y <= (ry+rh)
        );
    }

    @Override
    public void actionPerformed(ActionEvent ev) {
        repaint();
    }

    // FIXME: make multiple keys work together
    @Override
    public void keyPressed(KeyEvent ev) {
        int keycode = ev.getKeyCode();

        if (keycode == KeyEvent.VK_LEFT) {
            pd -= 4;
        }
        if (keycode == KeyEvent.VK_RIGHT) {
            pd += 4;
        }
        if (keycode == KeyEvent.VK_W || keycode == KeyEvent.VK_UP) {
            px += 4*Math.sin(Math.toRadians(pd));
            py += 4*Math.cos(Math.toRadians(pd));
            if (pointInWall(px, py)) {
                px -= 4*Math.sin(Math.toRadians(pd));
                py -= 4*Math.cos(Math.toRadians(pd));
            }
        }
        if (keycode == KeyEvent.VK_S || keycode == KeyEvent.VK_DOWN) {
            px -= 4*Math.sin(Math.toRadians(pd));
            py -= 4*Math.cos(Math.toRadians(pd));
            if (pointInWall(px, py)) {
                px += 4*Math.sin(Math.toRadians(pd));
                py += 4*Math.cos(Math.toRadians(pd));
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent ev) {
        // required to implement KeyListener, unused
    }

    @Override
    public void keyTyped(KeyEvent ev) {}
}
