import javax.swing.*;

public class TetrisGame {
    public static void main(String[] args) {
        GameModel model = new GameModel();
        GameView view = new GameView(model);
        
        JFrame f = new JFrame("Tetris");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(12 * 26 + 10, 26 * 23 + 25);
        f.add(view);
        f.setVisible(true);

        InputHandler inputHandler = new InputHandler(model);
        f.addKeyListener(inputHandler);

        // Game loop thread
        new Thread(() -> {
            while (true) {
                long startTime = System.currentTimeMillis();
                
                if (!model.isPaused()) {
                    model.dropDown();
                    view.update();
                }

                long duration = System.currentTimeMillis() - startTime;
                try {
                    Thread.sleep(Math.max(16 - duration, 0)); // Aim for ~60 FPS
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
