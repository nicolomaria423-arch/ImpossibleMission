package impossiblemission.model;

public class RoomObject {
	public String type;
	public int x, y; // Tile coordinates
	public RoomObject(String type, int x, int y) {
		this.type = type;
		this.x = x;
		this.y = y;
	}
}
