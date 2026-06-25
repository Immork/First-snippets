import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Minecraft2DFullGame extends JPanel implements KeyListener, MouseListener 
{
    // Constants
    final int TILE_SIZE = 40;
    final int WORLD_WIDTH = 30;
    final int WORLD_HEIGHT = 20;

    // Game state
    int[][] world = new int[WORLD_HEIGHT][WORLD_WIDTH]; // 0 = empty, 1 = dirt, 2 = grass
    int playerX = 5, playerY = 10;
    double velocityY = 0;
    boolean isJumping = false;
    boolean leftPressed = false, rightPressed = false;

    // Constructor
    public Minecraft2DFullGame() {
        JFrame frame = new JFrame("Minecraft 2D Full Game");
        frame.setSize(WORLD_WIDTH * TILE_SIZE + 16, WORLD_HEIGHT * TILE_SIZE + 39);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.addKeyListener(this);
        this.addMouseListener(this);
        frame.setVisible(true);

        generateWorld();

        Timer timer = new Timer(16, e -> {
            updateGame();
            repaint();
        });
        timer.start();
    }

    // Generate initial terrain
    void generateWorld() {
        for (int y = 12; y < WORLD_HEIGHT; y++) {
            for (int x = 0; x < WORLD_WIDTH; x++) {
                world[y][x] = 1; // Dirt
            }
        }
        for (int x = 0; x < WORLD_WIDTH; x++) {
            world[11][x] = 2; // Grass
        }
    }

    // Game logic
    void updateGame() {
        // Horizontal movement
        if (leftPressed && !collides(playerX - 1, playerY)) playerX--;
        if (rightPressed && !collides(playerX + 1, playerY)) playerX++;

        // Gravity
        velocityY += 0.5;
        int newY = playerY + (int) velocityY;
        if (velocityY > 0) {
            for (int y = playerY + 1; y <= newY; y++) {
                if (collides(playerX, y)) {
                    velocityY = 0;
                    isJumping = false;
                    return;
                }
                playerY = y;
            }
        } else {
            for (int y = playerY - 1; y >= newY; y--) {
                if (collides(playerX, y)) {
                    velocityY = 0;
                    return;
                }
                playerY = y;
            }
        }
    }

    // Collision detection
    boolean collides(int x, int y) {
        if (x < 0 || x >= WORLD_WIDTH || y < 0 || y >= WORLD_HEIGHT) return true;
        return world[y][x] != 0;
    }

    // Drawing
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.CYAN);

        // Draw world
        for (int y = 0; y < WORLD_HEIGHT; y++) {
            for (int x = 0; x < WORLD_WIDTH; x++) {
                if (world[y][x] == 1) {
                    g.setColor(new Color(139, 69, 19)); // Dirt
                    g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                } else if (world[y][x] == 2) {
                    g.setColor(Color.GREEN); // Grass
                    g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }

        // Draw player
        g.setColor(Color.BLUE);
        g.fillRect(playerX * TILE_SIZE, playerY * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        // Draw title
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Minecraft 2D", 10, 25);
    }

    // Keyboard input
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) leftPressed = true;
        if (key == KeyEvent.VK_RIGHT) rightPressed = true;
        if (key == KeyEvent.VK_SPACE && !isJumping) {
            velocityY = -8;
            isJumping = true;
        }
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) leftPressed = false;
        if (key == KeyEvent.VK_RIGHT) rightPressed = false;
    }

    public void keyTyped(KeyEvent e) {}

    // Mouse input
    public void mouseClicked(MouseEvent e) {
        int mx = e.getX() / TILE_SIZE;
        int my = e.getY() / TILE_SIZE;

        if (SwingUtilities.isLeftMouseButton(e)) {
            if (mx >= 0 && mx < WORLD_WIDTH && my >= 0 && my < WORLD_HEIGHT) {
                world[my][mx] = 1; // Place dirt
            }
        } else if (SwingUtilities.isRightMouseButton(e)) {
            if (mx >= 0 && mx < WORLD_WIDTH && my >= 0 && my < WORLD_HEIGHT) {
                world[my][mx] = 0; // Remove block
            }
        }
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    // Main method
    public static void main(String[] args) {
        new Minecraft2DFullGame();
    }
}
