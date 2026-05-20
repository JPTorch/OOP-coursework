package text_game;

public class Aggressive_Behaviour implements Behaviour {
    @Override
    public void act(Player player, Enemy enemy) {
        System.out.println("The enemy attacked you and dealt " + enemy.get_attack_dmg() + " damage.");
        player.take_damage(enemy.get_attack_dmg());
    }
}
