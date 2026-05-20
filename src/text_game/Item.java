package text_game;

public class Item {
    private String name;
    private int amt;
    private Item_Type item_type;
    private int durability;

    public Item(String name, int amt, Item_Type item_type, int durability) {
        this.name = name;
        this.amt = amt;
        this.item_type = item_type;
        this.durability = durability;
    }

    public String get_name() {
        return name;
    }

    public int get_amt() {
        return amt;
    }

    public Item_Type get_item_type() {
        return item_type;
    }

    public int get_durability() {
        return durability;
    }

    public void use_item(Player player, Enemy enemy) {
        durability--;

        item_type.act(player, enemy, this);
    }
}
