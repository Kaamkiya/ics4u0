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

    private int[][] map = {
        {0, 0, 600, 10},
        {0, 0, 10, 500},
        {590, 0, 10, 500},
        {0, 490, 600, 10},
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
    }

    // TODO: separate rendering from calculations
    public void paint(Graphics g) {
        super.paint(g);

        g.setColor(new Color(0xa6e3a1));
        for (int i = 0; i < map.length; i++) {
            g.fillRect(map[i][0], map[i][1], map[i][2], map[i][3]);
        }

        double startDir = pd;
        double rayDir = pd - FOV/2.0; // where to start casting rays from
        int numRays = 600/RESOLUTION; // the total amount of rays to cast
        double x = RESOLUTION/2.0; // the relative position of the ray being cast
        for (int i = 0; i < numRays; i++) {
            /* CASTING A SINGLE RAY */
            double rayx = px; // the current x position of the ray
            double rayy = py; // the current y position of the ray
            double dx = Math.sin(Math.toRadians(rayDir)); // the change in x value per "step"
            double dy = Math.cos(Math.toRadians(rayDir)); // the change in y value per "step"

            boolean touchingWall = false;
            for (int[] rect : map) {
                if (pointInRect(rayx, rayy, rect[0], rect[1], rect[2], rect[3])) touchingWall = true;
            }

            while (!touchingWall) {
                rayx += dx;
                rayy += dy;

                for (int[] rect : map) {
                    if (pointInRect(rayx, rayy, rect[0], rect[1], rect[2], rect[3])) touchingWall = true;
                }
            }
            
            /* END CASTING A SINGLE RAY */

            // For debugging: show each ray, instead of the 3d perspective
            /*g.setColor(new Color(0x89b4fa));
            g.drawLine((int)px, (int)py, (int)rayx, (int)rayy); // show the ray on the map
            */
            
            rayDir += (double)FOV/numRays;
            x += RESOLUTION;
        }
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
            pd += 4;
        }
        if (keycode == KeyEvent.VK_RIGHT) {
            pd -= 4;
        }
        if (keycode == KeyEvent.VK_W || keycode == KeyEvent.VK_UP) {
            px += 4*Math.sin(Math.toRadians(pd));
            py += 4*Math.cos(Math.toRadians(pd));
        }
        if (keycode == KeyEvent.VK_S || keycode == KeyEvent.VK_DOWN) {
            px -= 4*Math.sin(Math.toRadians(pd));
            py -= 4*Math.cos(Math.toRadians(pd));
        }
    }

    @Override
    public void keyReleased(KeyEvent ev) {
        // required to implement KeyListener, unused
    }
        

    @Override
    public void keyTyped(KeyEvent ev) {
        
    }
}
