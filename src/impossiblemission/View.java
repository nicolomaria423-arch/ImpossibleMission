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
import impossiblemission.model.RoomObject;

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
// queste variab. mi servono per la corsa	
	private BufferedImage[] run_right_frames;
    private int runFrame = 0;
    
	private BufferedImage idle_frame;
	private BufferedImage hat_frame;
	private BufferedImage crate_frame;
	private BufferedImage dog_frame;
	private BufferedImage plant_frame;
	private BufferedImage book_frame;
	private BufferedImage search_frame;
	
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
    	
    	this.idle_frame = spriteSheet.getSubimage(0, 0, 32, 52);
    	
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
        //corsa
        run_right_frames = new BufferedImage[4]; 
        for (int i = 0; i < 4; i++) {
            run_right_frames[i] = spriteSheet.getSubimage(i * 32, 0, 32, 52);
        }
        
        this.search_frame = spriteSheet.getSubimage(280, 0, 32, 52);
        
        // get the hat sprite
        File hat_file = new File ("assets/cappello.png");
        this.hat_frame = ImageIO.read(hat_file);  
        
        // get cassa
        File crate_file = new File ("assets/cassa.png");
        this.crate_frame = ImageIO.read(crate_file); 
        
        File dog_file = new File ("assets/cane.png");
        this.dog_frame = ImageIO.read(dog_file);  
        
        File plant_file = new File ("assets/pianta.png");
        this.plant_frame = ImageIO.read(plant_file);  
        
        File book_file = new File ("assets/libro.png");
        this.book_frame = ImageIO.read(book_file);  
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
		
		//  Draw Room Objects
        for (RoomObject obj : room.getRoomObjects()) {
            if (obj.type.equals("hat")) {
                g.drawImage(hat_frame, obj.x * T, obj.y * T, null);
            }
            if (obj.type.equals("crate")) {
                g.drawImage(crate_frame, obj.x * T, obj.y * T, null);
            }
            
            if (obj.type.equals("dog")) {
                g.drawImage(dog_frame, obj.x * T, obj.y * T, null);
            }
            
            if (obj.type.equals("plant")) {
                g.drawImage(plant_frame, obj.x * T, obj.y * T, null);
            }
            
            if (obj.type.equals("book")) {
                g.drawImage(book_frame, obj.x * T, obj.y * T, null);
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
			else if (model.getPlayerAction() == playerAction.RUN) {
				if (direction == playerDirection.RIGHT) {
	            g.drawImage(run_right_frames[runFrame], (int) player_pos.getX(), (int) player_pos.getY(), null);
				}
				// se deve essere sinistra l'immagine si specchia
				else {
					g.drawImage(run_right_frames[runFrame], (int) player_pos.getX() + 32, (int) player_pos.getY(), -32, 52, null);	
				}
	            
	            // Fa avanzare il frame dell'animazione
	            runFrame++;
	            if (runFrame >= run_right_frames.length) {
	                runFrame = 0;
	            }
	        }
			
			else if (model.getPlayerAction() == playerAction.SEARCH) {
		        runFrame = 0; 		     
		        g.drawImage(search_frame, (int) player_pos.getX(), (int) player_pos.getY(), null);
		    }
						
		else {
			runFrame = 0;
			if (direction == playerDirection.RIGHT) {
			g.drawImage(idle_frame, (int) player_pos.getX(), (int) player_pos.getY(), null);
			}
			else {  //omino fermo girato dallaltro lato
				g.drawImage(idle_frame, (int) player_pos.getX() + 32, (int) player_pos.getY(), -32, 52, null);
			}
		//	g.fillRect((int) player_pos.getX(), (int) player_pos.getY(), 24, 56);
//			g.fillRect((int) player_pos.getX(), (int) player_pos.getY(), 10, 40);
		}
        //}
			if (model.getPlayerAction() == playerAction.SEARCH) {
	            int x_bar = (int) player_pos.getX();
	            int y_bar = (int) player_pos.getY() - 15; // 15 pixel sopra la testa

	            // Sfondo della barra (Nero)
	            g.setColor(Color.BLACK);
	            g.fillRect(x_bar, y_bar, 32, 5); 

	            // Progresso (Verde)
	            g.setColor(Color.GREEN);

	            int barWidth = (int) (32 * (model.getSearchProgress() / 100.0));
	            g.fillRect(x_bar, y_bar, barWidth, 5);
	        }	
	}
}
