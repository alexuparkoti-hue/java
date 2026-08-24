import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/*moving ball animation, A ball moves across the screen from left to right, bouncing back when it hits the wall*/

class MovingBall extends JPanel implements ActionListener {
    private int x = 0;
    private int y = 150;
    private int speed = 5;
    private Timer timer;

    MovingBall() {
        // Timer fires every 30 miliseconds
        timer = new Timer(30, this);
        timer.start();
    }
    // called every 30ms by the time

    public void actionPerformed(ActionEvent e) {
        x += speed; // move ball to the right
        // if ball hits right wall, reverse direction
        if (x > getWidth() - 30 || x < 0) {
            speed = -speed;
        }
        repaint();
    }

    // draws the ball on screen
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(x, y, 30, 30);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moving Ball");
        frame.add(new MovingBall());
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}