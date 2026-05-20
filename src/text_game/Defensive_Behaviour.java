package text_game;

public class Defensive_Behaviour implements Behaviour {
    @Override
    public void act(Player player, Enemy enemy) {
        System.out.println("The enemy defended.");
        enemy.defend();
    }
}
