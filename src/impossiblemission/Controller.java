/**
 * 
 */
package impossiblemission;

import java.awt.event.KeyListener;

import impossiblemission.model.Model;

import java.awt.event.KeyEvent;

/**
 * 
 */
public class Controller implements KeyListener {
	private final Model model;

	/**
	 * 
	 */
	public Controller(Model model) {
		// TODO Auto-generated constructor stub
		this.model = model; 
	}
  
	// Inside Controller.java
	@Override
	public void keyPressed(KeyEvent e) {
	    switch (e.getKeyCode()) {
	        case KeyEvent.VK_LEFT -> model.movePlayer(-5, 0); // Smaller step for smooth motion
	        case KeyEvent.VK_RIGHT -> model.movePlayer(5, 0);
	        case KeyEvent.VK_SPACE -> model.movePlayer(); // Trigger the jump physics
	    }
	}

	@Override
    public void keyReleased(KeyEvent e) {
        // Optional: Stop movement, trigger animations, etc.
		model.stopPlayer();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not typically needed for movement
    }
}
