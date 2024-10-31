import java.awt.*;
import javax.swing.*;

public class GameView extends JPanel {
    private final GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawWell(g);
        drawCurrentPiece(g);
    }

    private void drawWell(Graphics g) {
        Color[][] well = model.getWell();
        for (int x = 0; x < 12; x++) {
            for (int y = 0; y < 24; y++) {
                g.setColor(well[x][y]);
                g.fillRect(x * 26, y * 26, 25, 25);
            }
        }
    }

    private void drawCurrentPiece(Graphics g) {
        Point origin = model.getPieceOrigin();
        int currentPiece = model.getCurrentPiece();
        int rotation = model.getRotation();
        for (Point p : model.Tetraminos[currentPiece][rotation]) {
            g.setColor(model.tetraminoColors[currentPiece]);
            g.fillRect((origin.x + p.x) * 26, (origin.y + p.y) * 26, 25, 25);
        }
    }

    public void update() {
        repaint();
    }
}
