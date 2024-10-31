import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputHandler implements KeyListener {
    private final GameModel model;

    public InputHandler(GameModel model) {
        this.model = model;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (model.isPaused()) {
            // Handle pause menu inputs here if needed
        } else {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    model.rotate(-1);
                    break;
                case KeyEvent.VK_DOWN:
                    model.dropDown(); // Make shapes drop faster
                    break;
                case KeyEvent.VK_LEFT:
                    model.move(-1);
                    break;
                case KeyEvent.VK_RIGHT:
                    model.move(1);
                    break;
                case KeyEvent.VK_SPACE:
                    model.setPaused(!model.isPaused());
                    break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}
