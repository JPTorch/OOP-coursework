package text_game;

import java.util.HashMap;
import java.util.ArrayList;

public class Game implements Screen {
    public Map map;
    private int pos;
    public Room room;
    
    public int player_x;
    public int player_y;

    public Player player;
    public HashMap<Integer, Enemy> enemies;
    public Enemy enemy;

    public boolean in_battle = false;

    private int max_rooms;

    public Inventory inventory;
    public ArrayList<Item> items;

    private String name;

    public boolean in_game = false;

    public Game() {
        this.items = new ArrayList<>();
        items.add(new Item("Sword", 10, new Weapon_Item_Type(), 5));
        items.add(new Item("Dagger", 6, new Weapon_Item_Type(), 5));
        items.add(new Item("Heal Potion", 5, new Healing_Item_Type(), 5));

        this.map = Map.get_instance();
        this.pos = 0;

        Room room = new Room(items);
        map.add_room(pos, room);

        this.max_rooms = 5;

        this.inventory = new Inventory();
        this.inventory.add_observer(new Inventory_UI());
    }

    @Override
    public void display_screen() {
        if (in_game) {
            if (this.room == null) {
                this.room = map.get_room(pos);
            }

            room.set_player_pos(player_x, player_y);

            this.enemies = room.get_enemies();

            int key = (player_x << 16) ^ (player_y & 0xFFFF);

            if (enemies.containsKey(key)) {
                this.enemy = enemies.get(key);
                in_battle = true;
            }

            if (room.get_item() != null && room.get_item_pos() == key) {
                inventory.add_item(room.get_item());
                room.item_remove();
            }

            if (!in_battle) {
                room.draw();
                System.out.println();
                System.out.println("Type 'left', 'right', 'up' or 'down' to move around the room or type 'quit' to quit to the menu.");
            }

            else {
                enemy.act_behaviour(player);
                System.out.println();

                player.display_info();
                System.out.println();
                enemy.display_info();
                System.out.println();
                System.out.println("Type 'attack' to attack the enemy or 'defend' to defend against an enemy.");

                if (inventory.get_items().size() > 0) {
                    System.out.println("Type 'use <item>' to use an item.");
                    inventory.display_inventory();
                }
            }

            for (Item item : inventory.get_items()) {
                if (item.get_durability() <= 0) {
                    inventory.remove_item(item);
                }
            }
        }

        else {
            System.out.println("Enter your name");
        }
    }

    @Override
    public void handle_input(String input, Screen_Manager manager) {
        if (in_game) {
            switch (input.toLowerCase()) {
                case "left":
                    if (!in_battle) {
                        if (player_x > 0) {
                            player_x -= 1;
                        }

                        Screen.clear();
                    }
                    
                    display_screen();
                    break;

                case "right":
                    if (!in_battle) {
                        if (player_x < room.get_width() - 1) {
                            player_x += 1;
                        }

                        Screen.clear();
                    }

                    display_screen();
                    break;

                case "down":
                    if (!in_battle) {
                        if (player_y < room.get_height() - 1) {
                            player_y += 1;
                        }

                        Screen.clear();
                    }

                    display_screen();
                    break;

                case "up":
                    if (!in_battle) {
                        if (player_y > 0) {
                            player_y -= 1;
                        }
                        
                        Screen.clear();
                    }

                    display_screen();
                    break;

                case "attack":
                    Screen.clear();

                    if (in_battle) {
                        if (enemy.get_health() - player.get_attack_dmg() <= 0) {
                            int key = (player_x << 16) ^ (player_y & 0xFFFF);

                            enemies.remove(key);
                            in_battle = false;
                            room.update_enemies(enemies);
                            player.reset_health();
                            
                            Screen.clear();

                            System.out.println("You defeated the enemy.\n");

                            if (enemies.size() == 0) {
                                if (pos + 1 == max_rooms) {
                                    manager.set_screen(new Win());
                                }

                                else {
                                    room = new Room(items);
                                    player_x = 0;
                                    player_y = 0;
                                    pos += 1;
                                    map.add_room(pos, room);

                                    System.out.println("You entered a new room\n");
                                }
                            }
                        }

                        enemy.take_damage(player.get_attack_dmg());
                        System.out.println("You attacked the enemy and dealt " + player.get_attack_dmg() + " damage.");
                        System.out.println();
                    }

                    else {
                        System.out.println("You are not in battle");
                    }

                    display_screen();
                    break;

                case "defend":
                    Screen.clear();

                    if (in_battle) {
                        player.defend(0);
                        System.out.println("You defended yourself.");
                        System.out.println();
                    }

                    else {
                        System.out.println("You are not in battle");
                    }

                    display_screen();
                    break;

                case "quit":
                    Screen.clear();
                    manager.set_screen(new Menu());
                    break;

                default:
                    Screen.clear();

                    if (in_battle) {
                        if (input.startsWith("use")) {
                            boolean used = false;

                            String sub = input.substring(4);

                            for (Item item : inventory.get_items()) {
                                if (sub.toLowerCase().equals(item.get_name().toLowerCase())) {
                                    item.use_item(player, enemy);
                                    used = true;
                                }
                            }

                            if (!used) {
                                System.out.println("You do not own that item.");
                            }        
                        }

                        else {
                            System.out.println("Invalid input\n");
                        }
                    }

                    else {
                        System.out.println("Invalid input\n");
                    }

                    display_screen();

                    break;
            }

            if (in_battle) {
                if (player.get_health() <= 0) {
                    manager.set_screen(new Lose());
                }
            }
        }

        else {
            Screen.clear();

            if (input.length() > 0) {
                this.name = input;
                this.player = new Player(name, 100, 5, 5);
                in_game = true;
                display_screen();
            }

            else {
                System.out.println("Your name cannot be empty.\n");
                display_screen();
            }
        }
    }
}