package text_game;

public class Defense_Item_Type implements Item_Type {
    @Override
    public void act(Player player, Enemy enemy, Item item) {
        System.out.println("You used the " + item.get_name() + " item. You defended " + item.get_amt() + " damage.");
        player.defend(item.get_amt());
    }
}