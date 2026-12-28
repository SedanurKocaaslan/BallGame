
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
 
public class BallGame extends JPanel {
   
    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    private static final int BALL_SIZE = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 12;
    private static final int PADDLE_Y = HEIGHT - 40;   
    private static final int SPEED = 3;
 
    
    private int ballX, ballY, dx, dy;
    private int paddleX = (WIDTH - PADDLE_WIDTH) / 2;
 

    private boolean dragging = false;
    private int offsetX;   
 
    public BallGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.WHITE);
        resetBall();
 
        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Rectangle paddle = new Rectangle(paddleX, PADDLE_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
                if (paddle.contains(e.getPoint())) {   
                    dragging = true;
                    offsetX = e.getX() - paddleX;
                }
            }
 
            @Override
            public void mouseDragged(MouseEvent e) {
                if (dragging) {
                    int newX = e.getX() - offsetX;
                    paddleX = Math.max(0, Math.min(newX, getWidth() - PADDLE_WIDTH));
                    repaint();
                }
            }
 
            @Override
            public void mouseReleased(MouseEvent e) {
                dragging = false;
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
 
        new Timer(10, e -> moveBall()).start();
    }
 
    private void resetBall() {
        ballX = (WIDTH - BALL_SIZE) / 2;
        ballY = (HEIGHT - BALL_SIZE) / 2;
        dx = SPEED;
        dy = SPEED;
    }
 
    private void moveBall() {
        int oldBottom = ballY + BALL_SIZE;
        ballX += dx;
        ballY += dy;
 
        
        if (ballX <= 0) {
            ballX = 0;
            dx = -dx;
        } else if (ballX >= getWidth() - BALL_SIZE) {
            ballX = getWidth() - BALL_SIZE;
            dx = -dx;
        }
 
       
        if (ballY <= 0) {
            ballY = 0;
            dy = -dy;
        }
 
        
        boolean crossedTop = oldBottom <= PADDLE_Y && ballY + BALL_SIZE >= PADDLE_Y;
        boolean overPaddle = ballX + BALL_SIZE >= paddleX && ballX <= paddleX + PADDLE_WIDTH;
        if (dy > 0 && crossedTop && overPaddle) {
            ballY = PADDLE_Y - BALL_SIZE;
            dy = -dy;
        }
 
        
        if (ballY > getHeight()) {
            resetBall();
        }
 
        repaint();
    }
 
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);   
 
        g.setColor(new Color(20, 90, 70));
        g.fillOval(ballX, ballY, BALL_SIZE, BALL_SIZE);
 
        g.setColor(new Color(20, 30, 60));
        g.fillRect(paddleX, PADDLE_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
    }
 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ball and Paddle");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new BallGame());
            frame.setResizable(false);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}