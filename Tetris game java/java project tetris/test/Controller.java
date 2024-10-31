import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Controller extends KeyAdapter {
    private final TetrisModel model;
    private final View view;

    public Controller(TetrisModel model, View view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (model.isGameOver()) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_R:
                    model.resetGame();  // Restart the game
                    view.resetView();   // Reset the view
                    break;
                case KeyEvent.VK_Q:
                    System.exit(0);     // Quit the game
                    break;
            }
        } else if (model.isPaused()) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_R:
                    model.resetGame();  // Restart the game
                    view.resetView();   // Reset the view
                    break;
                case KeyEvent.VK_Q:
                    System.exit(0);     // Quit the game
                    break;
                case KeyEvent.VK_SPACE:
                    togglePause();      // Toggle pause state when space is pressed
                    break;
            }
        } else {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    model.movePiece(-1);  // Move piece left
                    break;
                case KeyEvent.VK_RIGHT:
                    model.movePiece(1);   // Move piece right
                    break;
                case KeyEvent.VK_DOWN:
                    model.dropDown();      // Drop piece down faster
                    break;
                case KeyEvent.VK_UP:
                    model.rotatePiece(1);  // Rotate piece clockwise
                    break;
                case KeyEvent.VK_SPACE:
                    togglePause();         // Toggle pause state when space is pressed
                    break;
            }
            view.repaint();  // Update the view after any action
        }
    }

    private void togglePause() {
        if (model.isPaused()) {
            model.resumeGame();  // Ensure game is resumed
        } else {
            model.pauseGame();
        }
        view.togglePauseMenu();  // Show or hide the pause menu
    }
}
