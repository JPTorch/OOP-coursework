package text_game;

public class Screen_Manager {
    private Screen current_screen;

    public void set_screen(Screen screen) {
        this.current_screen = screen;
        current_screen.display_screen();
    }

    public Screen get_screen() {
        return current_screen;
    }
}