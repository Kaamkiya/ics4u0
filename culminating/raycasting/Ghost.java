import java.awt.Image;
import javax.swing.ImageIcon;

public class Ghost {
    private Vector pos;
    private Image img;

    public Ghost(Vector pos, ImageIcon img) {
        this.pos = pos;
        this.img = img.getImage();
    }

    public void wander() {
        // pos = pos.add(new Vector())
    }

    public Vector getPos() {
        return pos;
    }

    public Image getImage() {
        return img;
    }

    @Override
    public String toString() {
        return "(" + pos.getX() + ", " + pos.getY() + ")";
    }
}
