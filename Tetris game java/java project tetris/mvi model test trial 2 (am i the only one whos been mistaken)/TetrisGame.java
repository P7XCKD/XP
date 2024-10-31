import javax.swing.*;

public class TetrisGame {
    public static void main(String[] args) {
        GameModel model = new GameModel();
        GameView view = new GameView(model);
        InputHandler inputHandler = new InputHandler(model);

        JFrame frame = new JFrame("Tetris");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(12 * 26 + 10, 26 * 23 + 25);
        frame.add(view);
        frame.addKeyListener(inputHandler);
        frame.setVisible(true);

        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000);
                    if (!model.isPaused()) {
                        model.dropDown();
                        view.update();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
