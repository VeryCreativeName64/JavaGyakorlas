package main;

import controller.Controller;
import view.View;

public class Main {
    public static void main(String[] args) {
        // 1. Létrehozzuk a logikát (Controller)
        Controller controller = new Controller();

        // 2. Létrehozzuk a nézetet, és átadjuk neki a kontrollert + a fájlt
        View view = new View(controller, "src/gaming.txt");

        // 3. Elindítjuk a megjelenítést
        view.megjelenit();
    }
}