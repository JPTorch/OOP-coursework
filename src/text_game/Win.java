package text_game;

public class Win implements Screen {
    @Override
    public void display_screen() {
        Screen.clear();
        System.out.println("You Win!");
        System.exit(0);
    }

    @Override
    public void handle_input(String input, Screen_Manager manager) {

    }
}