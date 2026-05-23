import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CarGameStep4 extends JPanel implements ActionListener, KeyListener {
    Timer timer;
    int carX = 200;  // car starting X position
    int carY = 350;  // car Y position (fixed at bottom)
    int obstacleX = 150; // obstacle starting X
    int obstacleY = 0;   // obstacle starting Y

    public CarGameStep4() {
        timer = new Timer(30, this); // update every 30 ms
        timer.start();

        addKeyListener(this);
        setFocusable(true);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw background road
        g.setColor(Color.gray);
        g.fillRect(0, 0, 400, 400);

        // Draw player car
        g.setColor(Color.red);
        g.fillRect(carX, carY, 40, 60);

        // Draw obstacle car
        g.setColor(Color.blue);
        g.fillRect(obstacleX, obstacleY, 40, 60);
    }

    // This runs every 30 ms (Timer event)
    public void actionPerformed(ActionEvent e) {
        obstacleY += 5; // move obstacle down

        // If obstacle goes out of screen, reset to top
        if (obstacleY > 400) {
            obstacleY = 0;
            obstacleX = (int)(Math.random() * 350); // random X position
        }

        repaint(); // redraw screen
    }

    // Key controls
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && carX > 0) {
            carX -= 20; // move left
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT && carX < 360) {
            carX += 20; // move right
        }
        repaint();
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    // Main method
    public static void main(String[] args) {
        JFrame frame = new JFrame("Car Game Step 4");
        CarGameStep4 game = new CarGameStep4();
        frame.add(game);
        frame.setSize(400, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
