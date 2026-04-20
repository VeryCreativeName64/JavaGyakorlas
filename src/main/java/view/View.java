package view;

import controller.Controller;
import modell.Modell;
import java.util.List;
import java.util.Map;

public class View {
    private Controller ctrl;
    private String fajlnev;

    public View(Controller ctrl, String fajlnev) {
        this.ctrl = ctrl;
        this.fajlnev = fajlnev;
    }

    public void megjelenit() {
        System.out.println("--- Játékos Statisztika Rendszer (View osztályból) ---");

        List<Modell> jatekosok = ctrl.beolvas(fajlnev);

        if (jatekosok.isEmpty()) {
            System.out.println("Nincs megjeleníthető adat.");
            return;
        }

        // Adatok listázása
        for (Modell m : jatekosok) {
            System.out.println(m); // A Modell toString() metódusát használja
        }

        // Statisztikák
        double atlag = ctrl.atlagPontszam(jatekosok);
        int max = ctrl.legnagyobbPontszam(jatekosok);

        System.out.println("\nÖsszegzés:");
        System.out.printf("- Átlag: %.2f pont\n", atlag);
        System.out.println("- Legjobb eredmény: " + max + " pont");

        // Statisztika Map megjelenítése
        Map<String, Integer> stat = ctrl.statisztika(jatekosok);
        System.out.println("\nEloszlás:");
        stat.forEach((kategoria, szam) -> System.out.println(kategoria + ": " + szam + " fő"));
    }
}