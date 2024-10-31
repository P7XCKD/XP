import java.awt.*;
import javax.swing.*;

public class View extends JPanel {
    private static final long serialVersionUID = 1L;
    private TetrisModel model;
    private boolean pauseMenuVisible = false;

    public View(TetrisModel model) {
        this.model = model;
        setPreferredSize(new Dimension(12 * 26, 26 * 23));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    
        if (model.isGameOver()) {
            drawMainMenu(g); // Show main menu instead of game over
        } else {
            drawGame(g);
            if (pauseMenuVisible) {
                drawPauseMenu(g);
            }
        }
    }
    
    private void drawMainMenu(Graphics g) {
        g.setColor(new Color(0, 0, 0, 150));  // Semi-transparent background
        g.fillRect(0, 0, getWidth(), getHeight());
    
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Game Over", 50, 100);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + model.getScore(), 50, 150);
        g.drawString("Press 'R' to Restart", 50, 180);
        g.drawString("Press 'Q' to Quit", 50, 210);
    }
    
    private void drawGame(Graphics g) {
        // Paint the well
        g.fillRect(0, 0, 26 * 12, 26 * 23);
        Color[][] well = model.getWell();
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 23; j++) {
                g.setColor(well[i][j] != null ? well[i][j] : Color.BLACK);
                g.fillRect(26 * i, 26 * j, 25, 25);
            }
        }

        // Draw the score
        g.setFont(g.getFont().deriveFont(g.getFont().getSize() * 1.9f));
        g.setColor(Color.WHITE);
        g.drawString("" + model.getScore(), 19 * 12, 25);

        // Draw the currently falling piece
        drawPiece(g);
    }

    private void drawPiece(Graphics g) {
        g.setColor(model.getTetraminoColor());
        Point[] shape = model.getCurrentPieceShape();
        Point origin = model.getPieceOrigin();
        for (Point p : shape) {
            g.fillRect((p.x + origin.x) * 26, (p.y + origin.y) * 26, 25, 25);
        }
    }

    private void showGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", 40, 100);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Press 'R' to Restart", 50, 150);
    }

    public void togglePauseMenu() {
        pauseMenuVisible = !pauseMenuVisible;
        repaint();
    }
    

    private void drawPauseMenu(Graphics g) {
        g.setColor(new Color(0, 0, 0, 150));  // Semi-transparent background
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Paused", 50, 100);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Press 'R' to Restart", 50, 150);
        g.drawString("Press 'Q' to Quit", 50, 180);
    }

    public void resetView() {
        pauseMenuVisible = false;  // Hide the pause menu when the game restarts
        repaint();
    }
}
