import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class MiniMinecraft extends JPanel implements MouseListener {
    // Grid size
    private static final int ROWS = 20;
    private static final int COLS = 20;
    private static final int TILE_SIZE = 32;

    // Block types
    private static final int AIR = 0;
    private static final int GRASS = 1;
    private static final int DIRT = 2;
    private static final int STONE = 3;

    private int[][] world = new int[ROWS][COLS];
    private int selectedBlock = GRASS; // default block to place

    public MiniMinecraft() {
        setPreferredSize(new Dimension(COLS * TILE_SIZE, ROWS * TILE_SIZE));
        addMouseListener(this);
        generateWorld();
    }

    private void generateWorld() {
        Random rand = new Random();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                int pick = rand.nextInt(4); // 0 to 3
                world[r][c] = pick;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                g.setColor(getBlockColor(world[r][c]));
                g.fillRect(c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                g.setColor(Color.BLACK);
                g.drawRect(c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }
    }

    private Color getBlockColor(int block) {
        switch (block) {
            case GRASS: return new Color(34, 139, 34);
            case DIRT: return new Color(139, 69, 19);
            case STONE: return Color.GRAY;
            default: return new Color(135, 206, 235); // AIR = sky blue
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int col = e.getX() / TILE_SIZE;
        int row = e.getY() / TILE_SIZE;

        if (SwingUtilities.isLeftMouseButton(e)) {
            // Place selected block
            world[row][col] = selectedBlock;
        } else if (SwingUtilities.isRightMouseButton(e)) {
            // Remove block (set to AIR)
            world[row][col] = AIR;
        }
        repaint();
    }

    // Unused mouse events
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mini Minecraft");
        MiniMinecraft game = new MiniMinecraft();

        // Simple block selector at top
        JPanel controls = new JPanel();
        JButton grassBtn = new JButton("Grass");
        JButton dirtBtn = new JButton("Dirt");
        JButton stoneBtn = new JButton("Stone");

        grassBtn.addActionListener(e -> game.selectedBlock = GRASS);
        dirtBtn.addActionListener(e -> game.selectedBlock = DIRT);
        stoneBtn.addActionListener(e -> game.selectedBlock = STONE);

        controls.add(grassBtn);
        controls.add(dirtBtn);
        controls.add(stoneBtn);

        frame.setLayout(new BorderLayout());
        frame.add(controls, BorderLayout.NORTH);
        frame.add(game, BorderLayout.CENTER);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
