package impossiblemission.model;

public class Room {
	public static final int W = 40;
    public static final int H = 22;

    private final TileType[][] tiles = new TileType[W][H];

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
    }

    public TileType getTile(int x, int y) {
        if (x < 0 || y < 0 || x >= W || y >= H) return TileType.SOLID; // outside = wall
        return tiles[x][y];
    }
}