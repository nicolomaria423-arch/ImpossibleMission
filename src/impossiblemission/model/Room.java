package impossiblemission.model;
import java.util.ArrayList; 
import java.util.List;      

public class Room {
	public static final int W = 40;
    public static final int H = 22;

    private final TileType[][] tiles = new TileType[W][H];
    private List<RoomObject> roomObjects = new ArrayList<>();
    
    public Room() {
        // default: everything EMPTY
        for (int x = 0; x < W; x++) {
            for (int y = 0; y < H; y++) {
                tiles[x][y] = TileType.EMPTY;
            }
        }

        // floor on bottom row
        for (int x = 0; x < W; x++) {
            tiles[x][H - 1] = TileType.SOLID;
        }

        // example platform
        for (int x = 10; x < 18; x++) {
            tiles[x][H - 6] = TileType.SOLID;
        }
         
        roomObjects.add(new RoomObject("hat", 12, H-12));
        roomObjects.add(new RoomObject("crate", 5, H-2));  
        roomObjects.add(new RoomObject("dog", 15, H-7));   
        roomObjects.add(new RoomObject("plant", 25, H-2));  
        roomObjects.add(new RoomObject("book", 30, H-2));
    }

    public TileType getTile(int x, int y) {
        if (x < 0 || y < 0 || x >= W || y >= H) return TileType.SOLID; // outside = wall
        return tiles[x][y];
    }
    
    public List<RoomObject> getRoomObjects() {
        return roomObjects;
    }
}