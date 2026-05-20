package text_game;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private ArrayList<Item> items;
    private List<Inventory_Observer> observers;

    public Inventory() {
        this.items = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public void add_observer(Inventory_Observer observer) {
        observers.add(observer);
    }

    public void remove_observer(Inventory_Observer observer) {
        observers.remove(observer);
    }

    private void notify_observers() {
        for (Inventory_Observer observer : observers) {
            observer.on_inventory_changed(this);
        }
    }

    public void add_item(Item item) {
        items.add(item);
        notify_observers();
    }

    public void remove_item(Item item) {
        items.remove(item);
        notify_observers();
    }

    public ArrayList<Item> get_items() {
        return items;
    }

    public void display_inventory() {
        System.out.println("Items:");

        for (Item item : items) {
            System.out.println(item.get_name());
            System.out.println("- Amount: " + item.get_amt() + "\n- Durability: " + item.get_durability());
        }

        System.out.println();
    }
}