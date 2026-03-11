package impossiblemission;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import impossiblemission.model.Model;

public class ImpossibleMission {
    public static void main(String[] args) throws Exception {
    	SwingUtilities.invokeLater(() -> {
            try {
            	Model model = new Model();
            	View view = new View(model);
            	Controller controller = new Controller(model);
	
		        model.addObserver(view);
		
		        JFrame frame = new JFrame("Impossible Mission");
		        frame.add(view);
		        frame.setSize(800, 600);
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        frame.setVisible(true);
		        frame.addKeyListener(controller);     // Attach key listener
		        frame.setFocusable(true);   // Make sure frame can get key events
		        frame.requestFocusInWindow();         // Ask for focus
		
		        // Start game loop
		        new Timer(16, e -> model.updateGameState()).start();
            } catch (Exception e) {
            	e.printStackTrace();
            }
    	});
    }
}
