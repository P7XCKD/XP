import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TetrisModel model = new TetrisModel();  // Instantiate TetrisModel
            View view = new View(model);             // Pass model to View
            Controller controller = new Controller(model, view);  // Pass model and view to Controller

            JFrame frame = new JFrame("Tetris");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(view);
            frame.pack();
            frame.setVisible(true);
            frame.addKeyListener(controller);  // Add key listener to the frame

            model.init();  // Initialize the game model

            // Start the game loop
            new Timer(500, e -> {
                if (!model.isPaused()) {
                    model.dropDown();  // Drop the piece down
                    view.repaint();    // Update the view
                }
            }).start();
        });
    }
}
