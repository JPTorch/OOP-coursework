package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

import text_game.Game;
import text_game.Item;
import text_game.Player;
import text_game.Screen_Manager;
import text_game.Weapon_Item_Type;
import text_game.Room;
import text_game.Aggressive_Behaviour;
import text_game.Behaviour;
import text_game.Defensive_Behaviour;
import text_game.Enemy;

public class GameTest {
    @Test
    void test_player_cannot_move_left_past_boundary() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        game.player_x = 0;

        game.handle_input("left", manager);

        assertEquals(0, game.player_x);
    }

    @Test
    void test_player_cannot_move_right_past_boundary() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        Room room = new Room(game.items);

        game.room = room;

        game.player_x = room.get_width() - 1;

        game.handle_input("right", manager);

        assertEquals(room.get_width() - 1, game.player_x);
    }

    @Test
    void test_player_cannot_move_up_past_boundary() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        game.player_y = 0;

        game.handle_input("up", manager);

        assertEquals(0, game.player_y);
    }

    @Test
    void test_player_cannot_move_down_past_boundary() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        Room room = new Room(game.items);

        game.room = room;

        game.player_y = room.get_height() - 1;

        game.handle_input("down", manager);

        assertEquals(room.get_height() - 1, game.player_y);
    }

    @Test
    void test_player_move_left_one() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        game.player_x = 1;

        game.handle_input("left", manager);

        assertEquals(0, game.player_x);
    }

    @Test
    void test_player_move_right_one() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        Room room = new Room(game.items);

        game.room = room;

        game.player_x = 1;

        game.handle_input("right", manager);

        assertEquals(2, game.player_x);
    }

    @Test
    void test_player_move_up_one() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        game.player_y = 1;

        game.handle_input("up", manager);

        assertEquals(0, game.player_y);
    }

    @Test
    void test_player_move_down_one() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        Room room = new Room(game.items);

        game.room = room;

        game.player_y = 1;

        game.handle_input("down", manager);

        assertEquals(2, game.player_y);
    }

    @Test
    void test_enemy_encounter_triggers_combat() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();

        game.player = new Player("Test", 100, 5, 5);

        game.in_game = true;

        Room room = new Room(game.items);
        
        room.enemies.clear();

        Enemy e = new Enemy();
        int key = (1 << 16) ^ (0 & 0xFFFF);
        room.enemies.put(key, e);

        game.room = room;

        game.player_x = 0;
        game.player_y = 0;

        game.handle_input("right", manager);

        assertTrue(game.in_battle);
    }

    @Test
    void test_win_against_enemy() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();

        game.player = new Player("Test", 100, 5, 5);

        game.in_game = true;

        Room room = new Room(game.items);

        room.enemies.clear();

        Enemy e = new Enemy();
        e.health = 1;
        
        e.behaviours.clear();
        e.behaviours.put(1.0, new Aggressive_Behaviour());
        e.behaviours.put(0.0, new Defensive_Behaviour());

        int key = (1 << 16) ^ (0 & 0xFFFF);
        room.enemies.put(key, e);

        game.room = room;
        game.enemies = room.enemies;
        game.enemy = e;

        game.player_x = 0;
        game.player_y = 0;
        
        game.in_battle = true;

        game.handle_input("attack", manager);

        assertFalse(game.in_battle);
    }

    @Test
    void test_player_loses_health() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();

        game.player = new Player("Test", 100, 5, 5);

        game.in_game = true;

        game.player_x = 0;
        game.player_y = 0;

        game.player.take_damage(10);

        assertTrue(game.player.get_health() < 100);
    }

    @Test
    void test_enemy_attack_logic() {
        Player player = new Player("Test", 10, 5, 5);
        Enemy enemy = new Enemy();

        Behaviour aggressive = new Aggressive_Behaviour();

        enemy.behaviours.clear();
        enemy.behaviours.put(1.0, aggressive);

        enemy.behaviours_count.clear();
        enemy.behaviours_count.put(aggressive, 0);

        enemy.act_behaviour(player);
        assertTrue(player.get_health() < 10);
    }

    @Test
    void test_enemy_defend_logic() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();

        game.in_game = true;

        game.player = new Player("Test", 10, 5, 5);

        Room room = new Room(game.items);

        room.enemies.clear();

        game.enemy = new Enemy();

        Behaviour defensive = new Defensive_Behaviour();

        game.enemy.behaviours.clear();
        game.enemy.behaviours.put(1.0, defensive);

        game.enemy.behaviours_count.clear();
        game.enemy.behaviours_count.put(defensive, 0);

        game.enemy.health = 100;

        int key = (1 << 16) ^ (0 & 0xFFFF);
        room.enemies.put(key, game.enemy);

        game.in_battle = true;

        game.enemy.act_behaviour(game.player);

        game.handle_input("attack", manager);

        assertTrue(game.enemy.get_health() == 100);
    }

    @Test
    void test_item_pickup() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();

        game.player = new Player("Test", 100, 5, 5);

        game.in_game = true;

        Room room = new Room(game.items);

        Item i = new Item("Sword", 10, new Weapon_Item_Type(), 10);
        room.item = i;
        room.item_pos = (1 << 16) ^ (0 & 0xFFFF);

        game.room = room;

        game.player_x = 0;
        game.player_y = 0;

        int before = game.inventory.get_items().size();

        game.handle_input("right", manager);

        int after = game.inventory.get_items().size();

        assertEquals(before + 1, after);
    }

    @Test
    public void test_invalid_input() {
        Screen_Manager manager = new Screen_Manager();
        Game game = new Game();
        game.in_game = true;

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        game.handle_input("test", manager);
        
        String printed = out.toString();
        assertTrue(printed.contains("Invalid input"));
    }

    @Test 
    void test_player_death() {
        Player player = new Player("Test", 10, 5, 5);
        player.take_damage(10);
        assertEquals(0, player.get_health());
    }
}