package text_game;

public class Inventory_UI implements Inventory_Observer {
    @Override
    public void on_inventory_changed(Inventory inventory) {
        System.out.println("Inventory Changed");

        for (Item item : inventory.get_items()) {
            System.out.println("- " + item.get_name());
        }

        System.out.println();
    }
}