package text_game;

public class Player {
    private String name;
    private int max_health;
    private int health;
    private int attack_dmg;
    private int defense;
    private boolean defend = false;
    private int item_defense = 0;

    public Player(String name, int health, int attack_dmg, int defense) {
        this.name = name;
        this.max_health = health;
        this.health = max_health;
        this.attack_dmg = attack_dmg;
        this.defense = defense;
    }

    public String get_name() {
        return name;
    }

    public int get_health() {
        return health;
    }

    public int get_attack_dmg() {
        return attack_dmg;
    }

    public int get_defense() {
        return defense;
    }

    public void defend(int amt) {
        defend = true;

        item_defense = amt;
    }

    public void take_damage(int amt) {
        int n_amt = amt;

        if (defend) {
            if (item_defense > 0) {
                n_amt = Math.max(0, (amt - item_defense));
            }

            else {
                n_amt = Math.max(0, (amt - defense));
            }

            defend = false;
        }

        health -= n_amt;
    }

    public void heal(int amt) {
        health += amt;

        if (defend) {
            defend = false;
        }
    }

    public void reset_health() {
        health = max_health;
    }

    public void display_info() {
        System.out.println("Name: " + name + "\n" + "Health: " + health + "\n" + "Attack Damage: " + attack_dmg + "\n" + "Defense: " + defense);
    }
}