package TD2_2D.TP;

public class Dungeon {
    private final char[][] map;
    private final int height;
    private final int width;
    private final TileManager tileManager;

    public Dungeon(int height, int width, TileManager tileManager) {
        this.height = height;
        this.width = width;
        this.tileManager = tileManager;

        map = new char[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 || i == height - 1 || j == 0 || j == width - 1) {
                    map[i][j] = 'W';
                } else {
                    map[i][j] = ' ';
                }
            }
        }
    }

    public void displayDungeonInConsole(HitBox hero) {
        int heroRow = hero.y / tileManager.getHeight();
        int heroCol = hero.x / tileManager.getWidth();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == heroRow && j == heroCol) {
                    System.out.print('H');
                } else {
                    System.out.print(map[i][j]);
                }
            }
            System.out.println();
        }
    }
}

