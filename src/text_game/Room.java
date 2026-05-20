package text_game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Room {
    private int width;
    private int height;

    private char floor = '.';

    private int player_x;
    private int player_y;

    private char player_char = '@';
    private char enemy_char = 'e';
    private char item_char = 'i';

    private Random random;

    private int min_width = 10;
    private int max_width = 25;

    private int min_height = 10;
    private int max_height = 25;

    public HashMap<Integer, Enemy> enemies;

    private int min_amt_enemies = 3;
    private int max_amt_enemies = 5;
    private int amt_enemies;

    public Item item = null;
    public int item_pos;

    public Room(ArrayList<Item> items) {
        this.random = new Random();
        this.width = random.nextInt(min_width, max_width);

        this.random = new Random();
        this.height = random.nextInt(min_height, max_height);

        this.enemies = new HashMap<>();

        this.random = new Random();
        this.amt_enemies = random.nextInt(min_amt_enemies, max_amt_enemies);

        for (int i = 0; i < amt_enemies; i++) {
            this.random = new Random();
            int x = random.nextInt(2, width - 2);

            this.random = new Random();
            int y = random.nextInt(2, height - 2);

            int key = (x << 16) ^ (y & 0xFFFF);

            if (enemies.containsKey(key)) {
                amt_enemies -= 1;
            }

            else {
                enemies.put(key, new Enemy());
            }
        }

        this.random = new Random();

        if (random.nextInt(5) == 0) {
            this.random = new Random();
            int val = random.nextInt(0, items.size());
            int i = 0;

            for (Item item : items) {
                if (i == val) {
                    this.item = item;
                }

                i++;
            };

            this.random = new Random();
            int x = random.nextInt(2, width - 2);

            this.random = new Random();
            int y = random.nextInt(2, height - 2);

            this.item_pos = (x << 16) ^ (y & 0xFFFF);
        }
    }

    public int get_width() {
        return width;
    }

    public int get_height() {
        return height;
    }

    public HashMap<Integer, Enemy> get_enemies() {
        return enemies;
    }

    public void update_enemies(HashMap<Integer, Enemy> enemies) {
        this.enemies = enemies;
        this.amt_enemies = enemies.size();
    }

    public Item get_item() {
        return item;
    }

    public int get_item_pos() {
        return item_pos;
    }

    public void item_remove() {
        item = null;
    }

    public void set_player_pos(int x, int y) {
        this.player_x = x;
        this.player_y = y;
    }

    public void draw() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int key = (x << 16) ^ (y & 0xFFFF);

                if (enemies.containsKey(key)) {
                    System.out.print(enemy_char + " ");
                }

                else if (item != null && item_pos == key) {
                    System.out.print(item_char +  " ");
                }

                else if (x == player_x && y == player_y) {
                    System.out.print(player_char + " ");
                }

                else {
                    System.out.print(floor + " ");
                }
            }

            System.out.println();
        }

        System.out.println("\nAmount of enemies left: " + this.amt_enemies);
    }
}