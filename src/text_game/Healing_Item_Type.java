package text_game;

public class Healing_Item_Type implements Item_Type {
    @Override
    public void act(Player player, Enemy enemy, Item item) {
        System.out.println("You used the " + item.get_name() + " item. You healed.");
        player.heal(item.get_amt());
    }
}