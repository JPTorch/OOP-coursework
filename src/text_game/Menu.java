package text_game;

public class Menu implements Screen{
    @Override
    public void display_screen() {
        Screen.clear();

        System.out.println("---- Dungeon Escape ----");
        System.out.println("Type 'play' to play the game or type 'quit' to quit the game.");
    }

    @Override
    public void handle_input(String input, Screen_Manager manager) {
        switch (input.toLowerCase()) {
            case "play":
                Screen.clear();
                manager.set_screen(new Game());
                break;

            case "quit":
                Screen.clear();
                System.out.println("Quitting...");
                System.exit(0);
                break;

            default:
                Screen.clear();
                System.out.println("Invalid input\n");
                display_screen();
                break;
        }
    }
}
