import javax.swing.*;
import java.awt.*;

public class CarGameStep2 extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.red);
        g.fillRect(200, 350, 40, 60); // x, y, width, height
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("My Car Game");
        CarGameStep2 game = new CarGameStep2();
        frame.add(game);
        frame.setSize(400, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
