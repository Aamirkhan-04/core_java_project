package com.project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Random;

@SuppressWarnings("serial")
public class SnakeGame extends JPanel implements ActionListener, KeyListener {
    private final int WIDTH = 600;
    private final int HEIGHT = 600;
    private final int SIZE = 25;
    private final int COLS = WIDTH / SIZE;
    private final int ROWS = HEIGHT / SIZE;
    private Timer timer;
    private ArrayList<Point> snake;
    private Point food;
    private boolean specialFood = false;
    private int specialDuration = 0; 
    private int pendingGrowth = 0;   
    private int directionX = 1,directionY = 0;
    private boolean gameOver = false;
    private boolean paused = false;
    private int score = 0;
    private JButton pauseBtn;
    private JButton restartBtn;
    private JLabel infoLabel;
    private Random rand = new Random();
    public SnakeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(150, this);
        pauseBtn = new JButton("Pause");
        restartBtn = new JButton("Restart");
        infoLabel = new JLabel("Use Arrow Keys to move. P to Pause. R to Restart.");
        infoLabel.setForeground(Color.WHITE);
        pauseBtn.addActionListener(e -> togglePause());
        restartBtn.addActionListener(e -> {
            restartGame();
            requestFocusInWindow();
        });
        startGame();
        timer.start();
    }
    private void startGame() {
        snake = new ArrayList<>();      
        snake.add(new Point(COLS / 2, ROWS / 2));
        snake.add(new Point(COLS / 2 - 1, ROWS / 2));
        snake.add(new Point(COLS / 2 - 2, ROWS / 2));
        directionX = 1;
        directionY = 0;
        score = 0;
        gameOver = false;
        paused = false;
        pendingGrowth = 0;
        specialFood = false;
        specialDuration = 0;
        spawnFood();
    }
    private void restartGame() {
        startGame();
        repaint();
        if (!timer.isRunning()) timer.start();
    }
    private void togglePause() {
        if (gameOver) return;
        paused = !paused;
        if (paused) {
            timer.stop();
            pauseBtn.setText("Resume");
        } else {
            timer.start();
            pauseBtn.setText("Pause");
        }
        requestFocusInWindow();
        repaint();
    }
    private void spawnFood() {
        Point p;
        boolean onSnake;
        do {
            int x = rand.nextInt(COLS);
            int y = rand.nextInt(ROWS);
            p = new Point(x, y);
            onSnake = false;
            for (Point s : snake) {
                if (s.equals(p)) { onSnake = true; break; }
            }
        } while (onSnake);
        if (rand.nextDouble() < 0.18) { 
            specialFood = true;
            specialDuration = 300 + rand.nextInt(300); 
        } else {
            specialFood = false;
            specialDuration = 0;
        }
        food = p;
    }
    @Override
    protected void paintComponent(Graphics gg) {
        super.paintComponent(gg);
        Graphics2D g = (Graphics2D) gg.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(30, 30, 30));
        for (int i = 0; i <= COLS; i++) g.drawLine(i * SIZE, 0, i * SIZE, HEIGHT);
        for (int j = 0; j <= ROWS; j++) g.drawLine(0, j * SIZE, WIDTH, j * SIZE);
        if (specialFood) {
            drawGlowingFood(g, food.x * SIZE + SIZE / 2, food.y * SIZE + SIZE / 2, SIZE / 2 + 6);
        } else {
            g.setColor(Color.RED);
            g.fillOval(food.x * SIZE + 4, food.y * SIZE + 4, SIZE - 8, SIZE - 8);
        }    
        for (int i = snake.size() - 1; i >= 0; i--) {
            Point p = snake.get(i);
            int px = p.x * SIZE;
            int py = p.y * SIZE;
            float t = 1.0f - ((float) i / Math.max(1, snake.size()));
            Color segColor = blend(new Color(80, 200, 120), new Color(10, 100, 30), t);
            g.setColor(segColor);

            RoundRectangle2D rounded = new RoundRectangle2D.Float(px + 2, py + 2, SIZE - 4, SIZE - 4, SIZE / 2, SIZE / 2);
            g.fill(rounded);
            g.setColor(new Color(255, 255, 255, 60));
            g.fillOval(px + SIZE/4, py + SIZE/6, SIZE/6, SIZE/6);
        }
        drawHeadWithEyes(g);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 12, 24);
        if (paused) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("PAUSED", WIDTH / 2 - 80, HEIGHT / 2);
        }
        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.setColor(Color.RED);
            g.drawString("GAME OVER", WIDTH / 2 - 160, HEIGHT / 2 - 10);
            g.setFont(new Font("Arial", Font.BOLD, 22));
            g.setColor(Color.WHITE);
            g.drawString("Press R or use Restart button to play again", WIDTH / 2 - 230, HEIGHT / 2 + 30);
        }
        g.dispose();
    }
    private void drawHeadWithEyes(Graphics2D g) {
        Point head = snake.get(0);
        int px = head.x * SIZE;
        int py = head.y * SIZE;
        g.setColor(new Color(100, 230, 140));
        g.fillOval(px + 1, py + 1, SIZE - 2, SIZE - 2);
        g.setColor(new Color(0,0,0,40));
        g.fillOval(px + 4, py + SIZE - 8, SIZE - 12, 6);
        int eyeSize = SIZE / 6;
        int ex1 = px + SIZE/3;
        int ey1 = py + SIZE/3;
        int ex2 = px + SIZE/3;
        int ey2 = py + SIZE/3;
        if (directionX == 1) { 
            ex1 = px + SIZE - SIZE/3 - eyeSize;
            ey1 = py + SIZE/3;
            ex2 = px + SIZE - SIZE/3 - eyeSize;
            ey2 = py + (SIZE*2)/3 - eyeSize;
        } else if (directionX == -1) { 
            ex1 = px + SIZE/6;
            ey1 = py + SIZE/3;
            ex2 = px + SIZE/6;
            ey2 = py + (SIZE*2)/3 - eyeSize;
        } else if (directionY == -1) { 
            ex1 = px + SIZE/3;
            ey1 = py + SIZE/6;
            ex2 = px + (SIZE*2)/3 - eyeSize;
            ey2 = py + SIZE/6;
        } else if (directionY == 1) { 
            ex1 = px + SIZE/3;
            ey1 = py + SIZE - SIZE/3 - eyeSize;
            ex2 = px + (SIZE*2)/3 - eyeSize;
            ey2 = py + SIZE - SIZE/3 - eyeSize;
        }
        g.setColor(Color.WHITE);
        g.fillOval(ex1, ey1, eyeSize, eyeSize);
        g.fillOval(ex2, ey2, eyeSize, eyeSize);
        int pxOff = (int) (directionX * (eyeSize / 4.0));
        int pyOff = (int) (directionY * (eyeSize / 4.0));
        g.setColor(Color.BLACK);
        g.fillOval(ex1 + eyeSize/4 + pxOff, ey1 + eyeSize/4 + pyOff, eyeSize/2, eyeSize/2);
        g.fillOval(ex2 + eyeSize/4 + pxOff, ey2 + eyeSize/4 + pyOff, eyeSize/2, eyeSize/2);
    }
    private void drawGlowingFood(Graphics2D g, int cx, int cy, int outerRadius) {
        for (int r = outerRadius; r >= SIZE/2; r -= 3) {
            int alpha = Math.max(10, (int) (80.0 * (1.0 - (double)(outerRadius - r) / outerRadius)));
            g.setColor(new Color(255, 200, 50, alpha));
            int x = cx - r;
            int y = cy - r;
            g.fillOval(x, y, r * 2, r * 2);
        }
        g.setColor(new Color(255, 220, 80));
        g.fillOval(cx - SIZE/2 + 4, cy - SIZE/2 + 4, SIZE - 8, SIZE - 8);
        g.setColor(new Color(255, 255, 255, 140));
        g.fillOval(cx - SIZE/8, cy - SIZE/4, SIZE/8, SIZE/8);
    }
    private static Color blend(Color c1, Color c2, float t) {
        float r = c1.getRed() * t + c2.getRed() * (1 - t);
        float g = c1.getGreen() * t + c2.getGreen() * (1 - t);
        float b = c1.getBlue() * t + c2.getBlue() * (1 - t);
        return new Color(clamp((int) r), clamp((int) g), clamp((int) b));
    }
    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
    @SuppressWarnings("unused")
	@Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver || paused) return;
        Point head = snake.get(0);
        Point newHead = new Point(head.x + directionX, head.y + directionY);
        if (newHead.x < 0) newHead.x = COLS - 1;
        if (newHead.x >= COLS) newHead.x = 0;
        if (newHead.y < 0) newHead.y = ROWS - 1;
        if (newHead.y >= ROWS) newHead.y = 0;
        for (int i = 0; i < snake.size(); i++) {
            if (snake.get(i).equals(newHead)) {
                boolean tailWillMove = (pendingGrowth == 0 && !(newHead.equals(snake.get(snake.size() - 1))));        
                if (!(i == snake.size() - 1 && pendingGrowth == 0)) {
                    gameOver = true;
                    repaint();
                    return;
                }
            }
        }
        snake.add(0, newHead);      
        if (newHead.equals(food)) {
            if (specialFood) {
                score += 5;
                pendingGrowth += 3; 
            } else {
                score += 1;
                pendingGrowth += 1; 
            }           
            spawnFood();
        }       
        if (pendingGrowth > 0) {
            pendingGrowth--;
        } else {
            snake.remove(snake.size() - 1);
        } 
        if (specialFood) {
            specialDuration--;
            if (specialDuration <= 0) {
                spawnFood();
            }
        } else {
                 if (rand.nextDouble() < 0.005) { 
                specialFood = true;
                specialDuration = 200 + rand.nextInt(300);
            }
        }
        repaint();
    }  
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_P) {
            togglePause();
            return;
        }
        if (key == KeyEvent.VK_R) {
            restartGame();
            return;
        }
        if (gameOver || paused) return;
        if (key == KeyEvent.VK_UP && directionY != 1) {
            directionX = 0; directionY = -1;
        } else if (key == KeyEvent.VK_DOWN && directionY != -1) {
            directionX = 0; directionY = 1;
        } else if (key == KeyEvent.VK_LEFT && directionX != 1) {
            directionX = -1; directionY = 0;
        } else if (key == KeyEvent.VK_RIGHT && directionX != -1) {
            directionX = 1; directionY = 0;
        }
    }
    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
    public JPanel makeControlPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBackground(Color.DARK_GRAY);
        pauseBtn.setFocusable(false);
        restartBtn.setFocusable(false);
        infoLabel.setForeground(Color.WHITE);
        p.add(pauseBtn);
        p.add(restartBtn);
        p.add(Box.createHorizontalStrut(10));
        p.add(infoLabel);
        return p;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game - Cartoon Snake");
            SnakeGame game = new SnakeGame();
            frame.setLayout(new BorderLayout());
            frame.add(game, BorderLayout.CENTER);
            frame.add(game.makeControlPanel(), BorderLayout.SOUTH);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
            game.requestFocusInWindow();
        });
    }
}