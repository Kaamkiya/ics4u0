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

    public static final int FOV = 60;
    public static final int RESOLUTION = 2; // must be a number that divides the width of the screen

    private boolean turningLeft = false;
    private boolean turningRight = false;
    private boolean goingForwards = false;
    private boolean goingBackwards = false;

    public Game() {
        setBackground(new Color(0x1e1e2e));
        setFocusable(true);

        addKeyListener(this);

        timer = new Timer(17, this);
        timer.start();

        cd = new CollisionDetector(map);
        rc = new Raycaster(cd);
        p = new Player(300, 300, 0, cd);
    }

    public void paint(Graphics g) {
        super.paint(g);
        //drawDebugMode(g);
        drawPlayingMode(g);
    }

    public void drawDebugMode(Graphics g) {
        Raycaster.Rayinfo[] rays = rc.castRays(p.getPos(), p.getDir());

        g.setColor(new Color(0x89b4fa));
        for (var ray : rays) {
            g.drawLine(
                (int)p.getPos().getX(),
                (int)p.getPos().getY(),
                (int)ray.getX(),
                (int)ray.getY()
            );
        }

        g.setColor(new Color(0xa6e3a1));
        for (int i = 0; i < map.length; i++) {
            g.fillRect(map[i][0], map[i][1], map[i][2], map[i][3]);
        }
    }

    public void drawPlayingMode(Graphics g) {
        Raycaster.Rayinfo[] rays = rc.castRays(p.getPos(), p.getDir());
        double displayX = RESOLUTION/2.0;

        for (var ray : rays) {
            double dist = ray.getDist() *
                Math.cos(
                    Math.toRadians(ray.getDir() - p.getDir())
                ); // TODO: understand this

            double wallHeight = 6000/dist;

            double darknessFactor = 1 / (1 + dist * 0.01);
            g.setColor(new Color(
                (int)(darknessFactor*0x89),
                (int)(darknessFactor*0xb4),
                (int)(darknessFactor*0xfa)
            ));
            g.drawLine((int)displayX, (int)(300-wallHeight), (int)displayX, (int)(300+wallHeight));

            displayX += RESOLUTION;
        }
    }

    @Override
    public void actionPerformed(ActionEvent ev) {
        repaint();

        if (turningLeft) p.turn(-2);
        if (turningRight) p.turn(2);
        if (goingForwards) p.tryStep(2);
        if (goingBackwards) p.tryStep(-2);
    }

    @Override
    public void keyPressed(KeyEvent ev) {
        int keycode = ev.getKeyCode();

        if (keycode == KeyEvent.VK_LEFT) turningLeft = true;
        if (keycode == KeyEvent.VK_RIGHT) turningRight = true;
        if (keycode == KeyEvent.VK_W || keycode == KeyEvent.VK_UP) goingForwards = true;
        if (keycode == KeyEvent.VK_S || keycode == KeyEvent.VK_DOWN) goingBackwards = true;
    }

    @Override
    public void keyReleased(KeyEvent ev) {
        int keycode = ev.getKeyCode();

        if (keycode == KeyEvent.VK_LEFT) turningLeft = false;
        if (keycode == KeyEvent.VK_RIGHT) turningRight = false;
        if (keycode == KeyEvent.VK_W || keycode == KeyEvent.VK_UP) goingForwards = false;
        if (keycode == KeyEvent.VK_S || keycode == KeyEvent.VK_DOWN) goingBackwards = false;
    }

    @Override
    public void keyTyped(KeyEvent ev) {
        // required to implement KeyListener, unused
    }
}
