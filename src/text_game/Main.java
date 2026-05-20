package text_game;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Screen_Manager manager = new Screen_Manager();
        manager.set_screen(new Menu());

        Scanner scanner = new Scanner(System.in);

        while (true) {
            Screen screen = manager.get_screen();

            System.out.print("> ");
            String input = scanner.nextLine();
            screen.handle_input(input, manager);
        }
    }
}