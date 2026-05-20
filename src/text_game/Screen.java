package text_game;

public interface Screen {
    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public void display_screen();
    public void handle_input(String input, Screen_Manager manager);
}
