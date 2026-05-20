package text_game;

public class Lose implements Screen {
    @Override
    public void display_screen() {
        Screen.clear();
        System.out.println("You lose!");
        System.exit(0);
    }

    @Override
    public void handle_input(String input, Screen_Manager manager) {

    }
}