package text_game;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Random;

public class Enemy {
    private int min_health = 50;
    private int max_health = 100;
    public int health;

    private int min_attack_dmg = 5;
    private int max_attack_dmg = 10;
    private int attack_dmg;

    private int min_defense = 10;
    private int max_defense = 20;
    private int defense;
    private boolean defend = false;

    private Random random;

    public LinkedHashMap<Double, Behaviour> behaviours;
    private Behaviour behaviour;
    public HashMap<Behaviour, Integer> behaviours_count;
    
    public Enemy() {
        this.random = new Random();
        this.health  = random.nextInt(min_health, max_health);

        this.random = new Random();
        this.attack_dmg = random.nextInt(min_attack_dmg, max_attack_dmg);

        this.random = new Random();
        this.defense = random.nextInt(min_defense, max_defense);

        this.random = new Random();
        double chance_1 = random.nextDouble(0, 1);
        double chance_2 = 1 - chance_1;

        this.behaviours = new LinkedHashMap<>();
        behaviours.put(chance_1, new Aggressive_Behaviour());
        behaviours.put(chance_2, new Defensive_Behaviour());

        this.behaviours_count = new HashMap<>();

        for (Behaviour behaviour : behaviours.values()) {
            behaviours_count.put(behaviour, 0);
        }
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

    public void defend() {
        defend = true;
    }

    public void take_damage(int amt) {
        int n_amt = amt;

        if (defend) {
            n_amt = Math.max(0, (amt - defense));
            defend = false;
        }

        health = Math.max(health - n_amt, 0);
    }

    public void heal(int amt) {
        health += amt;

        if (defend) {
            defend = false;
        }
    }

    public void act_behaviour(Player player) {
        for (Behaviour b: behaviours_count.keySet()) {
            if (behaviours_count.get(b) >= 5) {
                behaviour = b;
                behaviours_count.put(b, 0);
                behaviour.act(player, this);
                return;
            }
        }

        double roll = random.nextDouble();
        double cumulative = 0.0;

        for (Double weight : behaviours.keySet()) {
            cumulative += weight;

            if (roll <= cumulative) {
                behaviour = behaviours.get(weight);

                int count = behaviours_count.get(behaviour);
                behaviours_count.put(behaviour, count + 1);

                behaviour.act(player, this);
                return;
            }
        }

        behaviour = behaviours.values().iterator().next();

        int count = behaviours_count.get(behaviour);
        behaviours_count.put(behaviour, count + 1);

        behaviour.act(player, this);
    }

    public void display_info() {
        System.out.println("Enemy\n" + "Health: " + health + "\n" + "Attack Damage: " + attack_dmg + "\n" + "Defense: " + defense);
    }
}