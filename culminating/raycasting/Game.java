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
    private final CollisionDetector cd;
    private final Player p;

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

    public Game() {
        setBackground(new Color(0x1e1e2e));
        setFocusable(true);

        addKeyListener(this);

        timer = new Timer(17, this);
        timer.start();

        cd = new CollisionDetector(map);
        rc = new Raycaster(map, cd);
        p = new Player(300, 300, 0);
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

        double rayDir = p.getDir() - FOV/2.0; // where to start casting rays from
        int numRays = 600/RESOLUTION; // the total amount of rays to cast

        for (int i = 0; i < numRays; i++) {
            Raycaster.Rayinfo info = rc.castSingleRay(p.getPos().getX(), p.getPos().getY(), rayDir);

            // For debugging: show each ray, instead of the 3d perspective
            g.setColor(new Color(0x89b4fa));
            g.drawLine((int)p.getPos().getX(), (int)p.getPos().getY(), (int)info.getX(), (int)info.getY()); // show the ray on the map

            rayDir += (double)FOV/numRays;
        }
    }

    public void paintPlayingMode(Graphics g) {
        double rayDir = p.getDir() - FOV/2.0; // where to start casting rays from
        int numRays = 600/RESOLUTION; // the total amount of rays to cast
        double displayX = RESOLUTION/2.0; // the x position at which the ray should be drawn on the screen

        for (int i = 0; i < numRays; i++) {
            double rawDist = rc.castSingleRay(p.getPos().getX(), p.getPos().getY(), rayDir).getDist();
            double dist = rawDist * Math.cos(Math.toRadians(rayDir - p.getDir())); // correct for fisheye effect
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

    @Override
    public void actionPerformed(ActionEvent ev) {
        repaint();
    }

    // FIXME: make multiple keys work together
    @Override
    public void keyPressed(KeyEvent ev) {
        int keycode = ev.getKeyCode();

        if (keycode == KeyEvent.VK_LEFT) {
            p.turn(-4);
        }
        if (keycode == KeyEvent.VK_RIGHT) {
            p.turn(4);
        }
        if (keycode == KeyEvent.VK_W || keycode == KeyEvent.VK_UP) {
            p.step(4);
            if (cd.pointInWall(p.getPos().getX(), p.getPos().getY())) {
                p.step(-4);
            }
        }
        if (keycode == KeyEvent.VK_S || keycode == KeyEvent.VK_DOWN) {
            p.step(-4);
            if (cd.pointInWall(p.getPos().getX(), p.getPos().getY())) {
                p.step(4);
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
