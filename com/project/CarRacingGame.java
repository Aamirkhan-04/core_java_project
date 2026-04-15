package com.project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
@SuppressWarnings("serial")
public class CarRacingGame extends JPanel implements ActionListener, KeyListener{

	    Timer timer = new Timer(10, this);
	    int playerX = 200, playerY = 500;   
	    int enemyX = 200, enemyY = -100;    
	    int speed = 5;                      
	    boolean gameOver = false;
	    public CarRacingGame() {
	        timer.start();
	        addKeyListener(this);
	        setFocusable(true);
	        setFocusTraversalKeysEnabled(false);
	    }
	    @Override
	    public void paint(Graphics g) {
	        super.paint(g);

	        g.setColor(Color.GRAY);
	        g.fillRect(100, 0, 200, 600);
	        g.setColor(Color.WHITE);
	        g.fillRect(195, 0, 10, 600);
	        g.setColor(Color.BLUE);
	        g.fillRect(playerX, playerY, 40, 80);
	        g.setColor(Color.RED);
	        g.fillRect(enemyX, enemyY, 40, 80);
	        if (gameOver) {
	            g.setFont(new Font("Arial", Font.BOLD, 40));
	            g.setColor(Color.BLACK);
	            g.drawString("GAME OVER!", 90, 300);
	            timer.stop();
	        }
	    }
	    @Override
	    public void actionPerformed(ActionEvent e) {
	       
	        enemyY += speed;
	        if (enemyY > 600) {
	            enemyY = -100;
	            enemyX = 100 + (int)(Math.random() * 160);
	            speed++;
	        }
	        if (new Rectangle(playerX, playerY, 40, 80)
	                .intersects(new Rectangle(enemyX, enemyY, 40, 80))) {
	            gameOver = true;
	        }

	        repaint();
	    }

	    @Override
	    public void keyPressed(KeyEvent e) {
	        if (!gameOver) {
	            if (e.getKeyCode() == KeyEvent.VK_LEFT && playerX > 110) {
	                playerX -= 20;
	            }
	            if (e.getKeyCode() == KeyEvent.VK_RIGHT && playerX < 250) {
	                playerX += 20;
	            }
	        }
	    }

	    public void keyTyped(KeyEvent e) {}
	    public void keyReleased(KeyEvent e) {}

	    public static void main(String[] args) {
	        JFrame frame = new JFrame("Car Racing Game");
	        CarRacingGame game = new CarRacingGame();

	        frame.add(game);
	        frame.setSize(400, 650);
	        frame.setVisible(true);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    }
	}


