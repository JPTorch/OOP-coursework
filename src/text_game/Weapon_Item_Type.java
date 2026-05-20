package text_game;

public class Weapon_Item_Type implements Item_Type {
    @Override
    public void act(Player player, Enemy enemy, Item item) {
        System.out.println("You used the " + item.get_name() + " item. You dealt " + item.get_amt() + " damage to the enemy.");
        enemy.take_damage(item.get_amt());
    }
}