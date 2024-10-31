import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;

public class GameModel {
    public final Point[][][] Tetraminos = {
        {{ new Point(0, 1), new Point(1, 1), new Point(2, 1), new Point(3, 1) },
         { new Point(1, 0), new Point(1, 1), new Point(1, 2), new Point(1, 3) }},
        {{ new Point(0, 1), new Point(1, 1), new Point(2, 1), new Point(2, 0) },
         { new Point(1, 0), new Point(1, 1), new Point(1, 2), new Point(2, 2) }},
        {{ new Point(0, 1), new Point(1, 1), new Point(2, 1), new Point(2, 2) },
         { new Point(1, 0), new Point(1, 1), new Point(1, 2), new Point(0, 2) }},
        {{ new Point(0, 0), new Point(0, 1), new Point(1, 0), new Point(1, 1) }},
        {{ new Point(1, 0), new Point(2, 0), new Point(0, 1), new Point(1, 1) },
         { new Point(0, 0), new Point(0, 1), new Point(1, 1), new Point(1, 2) }},
        {{ new Point(1, 0), new Point(0, 1), new Point(1, 1), new Point(2, 1) },
         { new Point(1, 0), new Point(0, 1), new Point(1, 1), new Point(1, 2) }},
        {{ new Point(0, 0), new Point(1, 0), new Point(1, 1), new Point(2, 1) },
         { new Point(1, 0), new Point(0, 1), new Point(1, 1), new Point(0, 2) }}
    };

    public final Color[] tetraminoColors = {
        Color.cyan, Color.blue, Color.orange, Color.yellow,
        Color.green, Color.white, Color.red
    };

    private Point pieceOrigin;
    private int currentPiece;
    private int rotation;
    private ArrayList<Integer> nextPieces = new ArrayList<>();
    private Color[][] well;
    private boolean isPaused = false;

    public GameModel() {
        init();
    }

    private void init() {
        well = new Color[12][24];
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 24; j++) {
                well[i][j] = (i == 0 || i == 11 || j == 23) ? Color.GRAY : Color.BLACK;
            }
        }
        newPiece();
    }

    public void newPiece() {
        pieceOrigin = new Point(5, 2);
        rotation = 0;

        if (nextPieces.isEmpty()) {
            Collections.addAll(nextPieces, 0, 1, 2, 3, 4, 5, 6);
            Collections.shuffle(nextPieces);
        }
        currentPiece = nextPieces.remove(0);

        if (collidesAt(pieceOrigin.x, pieceOrigin.y, rotation)) {
            // Game over logic here
        }
    }

    private boolean collidesAt(int x, int y, int rotation) {
        for (Point p : Tetraminos[currentPiece][rotation]) {
            if (well[p.x + x][p.y + y] != Color.BLACK) {
                return true;
            }
        }
        return false;
    }

    public void rotate(int i) {
        int newRotation = (rotation + i) % 4;
        if (newRotation < 0) newRotation = 3;
        if (!collidesAt(pieceOrigin.x, pieceOrigin.y, newRotation)) {
            rotation = newRotation;
        }
    }

    public void move(int i) {
        if (!collidesAt(pieceOrigin.x + i, pieceOrigin.y, rotation)) {
            pieceOrigin.x += i;
        }
    }

    public void dropDown() {
        if (!collidesAt(pieceOrigin.x, pieceOrigin.y + 1, rotation)) {
            pieceOrigin.y += 1;
        } else {
            fixToWell();
        }
    }

    public void fixToWell() {
        for (Point p : Tetraminos[currentPiece][rotation]) {
            well[pieceOrigin.x + p.x][pieceOrigin.y + p.y] = tetraminoColors[currentPiece];
        }
        newPiece();
    }

    public Color[][] getWell() {
        return well;
    }

    public Point getPieceOrigin() {
        return pieceOrigin;
    }

    public int getCurrentPiece() {
        return currentPiece;
    }

    public int getRotation() {
        return rotation;
    }

    public void setPaused(boolean paused) {
        isPaused = paused;
    }

    public boolean isPaused() {
        return isPaused;
    }
}
