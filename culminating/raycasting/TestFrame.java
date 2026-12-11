import javax.swing.JFrame;

public class TestFrame extends JFrame {
    public TestFrame() {
        Game g = new Game(); // Instantiate the game
        add(g); // Add the game to the JFrame
        setResizable(false); // Do not allow the user to resize the game
        setSize(600, 500); // Set the size to 600x500 pixels
        setTitle("Test Frame"); // Set the window title to platformer
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Shut down the program when the window is closed
        setVisible(true); // Make the JFrame visible
        g.requestFocusInWindow(); // Give the input focus to the game
    }

    public static void main(String[] args) {
        new TestFrame();
    }
}
