import javax.swing.*;
import java.awt.*;

public class GameView extends JPanel {
    private final GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(12 * 26, 24 * 26)); // Set preferred size for the panel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Paint the well
        g.fillRect(0, 0, 12 * 26, 24 * 26);
        Color[][] well = model.getWell();
        
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 24; j++) {
                g.setColor(well[i][j]);
                g.fillRect(26 * i, 26 * j, 25, 25);
            }
        }

        // Draw the current score
        g.setColor(Color.WHITE);
        g.setFont(g.getFont().deriveFont(g.getFont().getSize() * 1.9f));
        g.drawString(String.valueOf(model.getScore()), 19 * 12, 25);

        // Draw the falling piece
        drawPiece(g);
    }

    private void drawPiece(Graphics g) {
        g.setColor(model.getTetraminoColor());
        for (Point p : model.getTetraminoPoints()) {
            g.fillRect((p.x + model.getPieceOrigin().x) * 26, 
                       (p.y + model.getPieceOrigin().y) * 26, 
                       25, 25);
        }
    }

    public void update() {
        repaint();
    }
}
