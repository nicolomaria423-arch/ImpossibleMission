package impossiblemission.model;

import java.awt.Point;

public class Player {
    private int x_pos;
    private int y_pos;
    private double velY = 0;
    private boolean isGrounded = false;

    public void applyGravity(double gravity) {
        if (!isGrounded) {
            velY += gravity;
        }
        y_pos += (int)velY;
    }

    public void setGrounded(boolean grounded) {
        this.isGrounded = grounded;
        if (grounded) velY = 0;
    }
    
    public enum playerAction {
    	STAND,
    	RUN,
    	JUMP,
    	SEARCH
    }
    public enum playerDirection {
    	RIGHT,
    	LEFT
    }
    
    private playerAction action;
    private playerDirection direction;

    public Player() {
        x_pos = 0;
        y_pos = 0;
        action = playerAction.STAND;
        direction = playerDirection.RIGHT;
    }
    public void move(int dx, int dy) {
        action = playerAction.RUN;
        direction = (dx <= 0) ? playerDirection.LEFT : playerDirection.RIGHT;
        x_pos += dx;
        y_pos += dy;
    }

    public void setY(int newY) { this.y_pos = newY; }
    
    public void setX(int newX) { this.x_pos = newX; }
    
    public Point getPosition() {
        return new Point(x_pos, y_pos);
    }

    public void jump() {
        if (isGrounded) {
            this.action = playerAction.JUMP;
            this.velY = -16.0; // Negative moves UP in Java Swing
            this.isGrounded = false;
        }
    }
    
    /* old jump functionality
    public void jump() {
        action = playerAction.JUMP;
        x_pos += (direction == playerDirection.RIGHT) ? 40 :  -40;
    }*/

    public void stop() {
        action = playerAction.STAND;
    }

    public playerAction getAction() {
    	return action;
    }
    
    public playerDirection getDirection() {
    	return direction;
    }
    
    public void setAction(playerAction action) {
        this.action = action;
    }

    public void setDirection(playerDirection direction) {
        this.direction = direction;
    }
}
