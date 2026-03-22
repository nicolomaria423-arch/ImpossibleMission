
/**
 * 
 */
package impossiblemission;

import java.awt.event.KeyListener;

import impossiblemission.model.Model;
import java.awt.event.KeyEvent;
import impossiblemission.model.Player.playerDirection;
import impossiblemission.model.Player.playerAction;
import javax.swing.Timer;
/**
 * 
 */
public class Controller implements KeyListener {
	private final Model model;


	public Controller(Model model) {
		this.model = model; 
		
		Timer gameLoop = new Timer(20, e -> {
            model.updateGameState(); 
        });
        gameLoop.start();
	}
  
	// Inside Controller.java
	@Override
	public void keyPressed(KeyEvent e) {
	    switch (e.getKeyCode()) {
	        case KeyEvent.VK_LEFT -> {
                model.setPlayerDirection(playerDirection.LEFT);
                model.setPlayerAction(playerAction.RUN); 
                model.movePlayer(-5, 0);
	        }
	       // model.movePlayer(-5, 0);// Smaller step for smooth motion
	        case KeyEvent.VK_RIGHT -> {
	        model.setPlayerDirection(playerDirection.RIGHT);
            model.setPlayerAction(playerAction.RUN);
            model.movePlayer(5, 0);
        }
	        //model.movePlayer(5, 0);
	        case KeyEvent.VK_SPACE -> {
	        model.setPlayerAction(playerAction.JUMP);
            model.movePlayer(); 
        }
	       // model.movePlayer(); // Trigger the jump physics
	        case KeyEvent.VK_UP -> model.startSearching(); 
	    }
	}

	@Override
    public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		if (model.getPlayerAction() != playerAction.SEARCH) {
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_UP) {
            model.setPlayerAction(playerAction.STAND);
        }
        // Optional: Stop movement, trigger animations, etc.
		model.stopPlayer();
    }
		
	}

    @Override
    public void keyTyped(KeyEvent e) {
        // Not typically needed for movement
    }
}
