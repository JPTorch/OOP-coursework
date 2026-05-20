package text_game;

import java.util.HashMap;

public class Map {
    private static Map instance;
    private HashMap<Integer, Room> map;

    public Map() {
        this.map = new HashMap<>();
    }

    public static Map get_instance() {
        if (instance == null) {
            instance = new Map();
        }

        return instance;
    }

    public void add_room(int pos, Room room) {
        map.put(pos, room);
    }

    public Room get_room(int pos) {
        return map.get(pos);
    }
}