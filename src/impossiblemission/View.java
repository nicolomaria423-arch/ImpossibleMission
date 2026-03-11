/**
 * 
 */
package impossiblemission;

import javax.swing.JPanel;

import impossiblemission.model.Model;
import impossiblemission.model.Player.playerAction;
import impossiblemission.model.Player.playerDirection;
import impossiblemission.model.Room;
import impossiblemission.model.TileType;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * 
 */
public class View extends JPanel implements ModelObserver {
	private Model model;
	private BufferedImage[] jump_right_frames;
	private Boolean isJumping = false;
	private playerDirection direction = playerDirection.RIGHT;
	private Point finalPosition;
	
	private int jumpFrame = 0;

    public View (Model model) throws Exception {
    	this.model = model;
		fetchSprites(); 
    }
   
    private void fetchSprites() throws Exception {
    	File spriteFile = new File("assets/sprite_no_bg1.png");
        // System.out.println("Exists? " + spriteFile.exists());
        // System.out.println("Can read? " + spriteFile.canRead());
        // System.out.println("Path: " + spriteFile.getAbsolutePath());
    	BufferedImage spriteSheet = ImageIO.read(spriteFile);
    	
    	int[] xOffsets = {0, 32, 60, 90, 123, 152, 183, 208, 237, 275, 307, 332, 355};
        int [] widths = new int [12];
        for(int i = 0; i < 12; i++) {
            widths[i] = xOffsets[i + 1] - xOffsets[i];
        }
        final int frameHeight = 52;
        final int runStartX = 0;
        jump_right_frames = new BufferedImage[12];
        
        for (int i = 0; i < 12; i++) {
            int x = runStartX + xOffsets[i];
            jump_right_frames[i] = spriteSheet.getSubimage(x, 52, widths[i], frameHeight);
        }
    }
    
	@Override
	public void onModelChanged() {
		// TODO Auto-generated method stub
		repaint ();
	}
	
	@Override 
	public void paintComponent (Graphics g) {
		super.paintComponent (g); //chiama il metodo di jpanel che dipinge la finestra
		
		// draw room
		Room room = model.getRoom();
		int T = 32; // tile size in pixels

		for (int x = 0; x < Room.W; x++) {
		    for (int y = 0; y < Room.H; y++) {
		        if (room.getTile(x, y) == TileType.SOLID) {
		            g.setColor(Color.DARK_GRAY);
		            g.fillRect(x * T, y * T, T, T);
		        }
		    }
		}
		
		// draw player, enemies ecc
		//Image currentFrame;
		Point player_pos = model.getPlayerPosition();
		direction = model.getPlayerDirection();

		g.setColor(Color.GREEN);
		// g.fillRect((int) player_pos.getX(), (int) player_pos.getY(), 5, 40);
		//g.drawImage(currentFrame, (int) player_pos.getX(), (int) player_pos.getY(), null);
		
//		super.paintComponent(g);
        //Graphics2D g2 = (Graphics2D) g;
        //if (direction == -1) {
        //    g2.drawImage(frames[currentFrame], x + frameWidth, y, -frameWidth, frameHeight, null);
        //} else {
			if(model.getPlayerAction() == playerAction.JUMP) {
				isJumping = true;
				jumpFrame = 0;
			}
			if(isJumping) {
				finalPosition = player_pos;
				int jump_interval = 40 / 12;
				int delta = (12 - jumpFrame + 1) * jump_interval;
				int pos_x = (int) player_pos.getX() + ((direction == playerDirection.RIGHT) ? -delta : delta);
	            g.drawImage(jump_right_frames[jumpFrame], pos_x, (int) player_pos.getY(), null);
	            jumpFrame++;
	            if(jumpFrame == jump_right_frames.length) {
	            	isJumping = false;
	            }
			}
		else {
			g.fillRect((int) player_pos.getX(), (int) player_pos.getY(), 24, 56);
//			g.fillRect((int) player_pos.getX(), (int) player_pos.getY(), 10, 40);
		}
        //}
	}
}
