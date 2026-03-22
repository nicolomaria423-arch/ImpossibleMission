/**
 * 
 */
package impossiblemission.model;

import java.util.ArrayList;

import java.util.List;
import java.awt.Point;

import impossiblemission.ModelObserver;
import impossiblemission.model.Player.playerAction;
import impossiblemission.model.Player.playerDirection;

/**
 * 
 */
public final class Model {

	private final List<ModelObserver> observerers = new ArrayList<>();
	
	private int searchProgress = 0; 
    private RoomObject currentObject = null;

    public int getSearchProgress() { 
        return searchProgress; 
    }
    

    public void addObserver(ModelObserver o) {
        observerers.add(o);
    }

    public void removeObserver(ModelObserver o) {
        observerers.remove(o);
    }

    public void notifyObservers() {
        for (ModelObserver o : observerers) {
            o.onModelChanged();
        }
    }
    
    public void setPlayerAction(playerAction action) {
        this.player.setAction(action);
        notifyObservers();
    }
    
    public void setPlayerDirection(playerDirection direction) {
        this.player.setDirection(direction);
        notifyObservers(); 
    }

	private Player player;
	private final Room room = new Room();
	/**
	 * 
	 */
	public Model() {
		this.player = new Player();
		// TODO Auto-generated constructor stub
		// lulu
		// 
	}
	
	public void movePlayer(int dx, int dy) {
	    // 1. Move the player's internal coordinates
	    this.player.move(dx, dy);
	    
	    // 2. Add Wall Detection (0 and Frame Width)
	    int playerX = (int) player.getPosition().getX();
	    int playerWidth = 10; // The width you used in View.java
	    int roomPixelWidth = Room.W * 32; // 40 tiles * 32 pixels

	    // Left Wall constraint
	    if (playerX < 0) {
	        player.setX(0); 
	    }
	    
	    // Right Wall constraint
	    if (playerX + playerWidth > roomPixelWidth) {
	        player.setX(roomPixelWidth - playerWidth);
	    }

	    // 3. Update the rest of the game (gravity, etc.) and tell View to repaint
	    updateGameState();
	}
	
	public void movePlayer() {
		// depending on room and position (e.g., cannot jump inside elevator)
		this.player.jump();
		updateGameState();
	}
	
	public void startSearching() {
		Point p = player.getPosition();
	    java.awt.Rectangle playerRect = new java.awt.Rectangle(p.x, p.y, 32, 52);

	    for (RoomObject obj : room.getRoomObjects()) {
	        java.awt.Rectangle objRect = new java.awt.Rectangle(obj.x * 32, obj.y * 32, 32, 32);
	        
	        // NON è oggetto da raccogliere subito
	        if (playerRect.intersects(objRect) && !obj.type.equals("hat") && !obj.type.equals("dog")) {
	            this.player.setAction(playerAction.SEARCH);
	            this.currentObject = obj;
                this.searchProgress = 0;
	            break; 
	        }
	    }
	    notifyObservers();
	}

	public void stopPlayer() {
		this.player.stop();
		updateGameState();
	}

	public Point getPlayerPosition() {
		return player.getPosition();
	}

	public playerAction getPlayerAction() {
		return player.getAction();
	}
	public playerDirection getPlayerDirection() {
		return player.getDirection();
	}

	public void updateGameState() {
		// update logic and state of all objects:
		// move avatar, avatar death? move robot, objects disappear? show search bar? ecc
		player.applyGravity(0.8); // 1. Apply gravity
	    checkCollisions();        // 2. Check tiles
	    
	    //barra sopra omino
	    if (player.getAction() == playerAction.SEARCH) {
            searchProgress += 2; // Velocità di caricamento
            
            if (searchProgress >= 100) {
                if (currentObject != null) {
                    room.getRoomObjects().remove(currentObject);
                }
                player.setAction(playerAction.STAND);
                searchProgress = 0;
                currentObject = null;
            }
        } else {
            searchProgress = 0; // Reset se l'omino si muove
        }
	    
	    java.awt.Rectangle playerRect = new java.awt.Rectangle(player.getPosition().x, player.getPosition().y, 32, 52);

	    // Questa riga controlla tutti gli oggetti: se sono "hat" o "egg" e l'omino ci passa sopra, spariscono
	    room.getRoomObjects().removeIf(obj -> 
	        (obj.type.equals("hat") || obj.type.equals("dog")) && 
	        playerRect.intersects(new java.awt.Rectangle(obj.x * 32, obj.y * 32, 32, 32))
	    );
	    
	    notifyObservers();        // 3. Redraw
	}
	
	private void checkCollisions() {
		Point pos = player.getPosition();
	    int playerWidth = 10; // From your View.java g.fillRect call
	    int T = 32; // Tile size from your View
	    int roomPixelWidth = Room.W * T; // 40 * 32 = 1280
	    
	 // Left Wall Collision
	    if (pos.x < 0) {
	        player.setX(0); // Snap to left edge
	    }

	    // Right Wall Collision
	    if (pos.x + playerWidth > roomPixelWidth) {
	        player.setX(roomPixelWidth - playerWidth); // Snap to right edge
	    }
	    
	    // Calculate which tile the player's feet are in
	    int footX = (int) pos.getX() / T;
	    int footY = (int) (pos.getY() + 40) / T; // 40 is player height

	    if (room.getTile(footX, footY) == TileType.SOLID) {
	        player.setGrounded(true);
	        // Snap player to the top of the tile so they don't sink
	        player.setY(footY * T - 40); 
	    } else {
	        player.setGrounded(false);
	    }
	}
	public void doSomething() {
	}
	
	public Room getRoom() {
		return room;
	}

}
