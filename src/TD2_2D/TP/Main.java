package TD2_2D.TP;

public class Main {
    public static void main(String[] args) {
        TileManager tileManager = new TileManager(32, 32);

        Dungeon dungeon = new Dungeon(10, 15, tileManager);

        HitBox hero = new HitBox(64, 64, tileManager.getWidth(), tileManager.getHeight());

        dungeon.displayDungeonInConsole(hero);

        HitBox obstacle = new HitBox(64, 96, tileManager.getWidth(), tileManager.getHeight());
        System.out.println("\nLe héros intersecte l'obstacle ? " + hero.intersect(obstacle));
    }
}
