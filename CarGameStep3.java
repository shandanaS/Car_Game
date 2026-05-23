import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CarGameStep3 extends JPanel implements KeyListener {
    int carX = 200;
    int carY = 350;

    public CarGameStep3() {
        addKeyListener(this);
        setFocusable(true);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.red);
        g.fillRect(carX, carY, 40, 60);
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            carX -= 20;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            carX += 20;
        }
        repaint();
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("My Car Game");
        CarGameStep3 game = new CarGameStep3();
        frame.add(game);
        frame.setSize(400, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
