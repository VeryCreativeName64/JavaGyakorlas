package controller;

import modell.Modell;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;


public class Controller {

    public List<Modell> beolvas(String fajlnev) {
        List<Modell> lista = new ArrayList<>();
        try  {
            List<String> sorok = Files.readAllLines(Path.of(fajlnev));
            for (int i = 0; i < sorok.size(); i++) {
                lista.add(new Modell(sorok.get(i)));
            }
        } catch (IOException e) {
            System.err.println("HIBA: A fájl nem található! (" + fajlnev + ")");
        }
        return lista;
    }

    private List<Integer> kinyer(List<Modell> lista){
        List<Integer> pontok = new ArrayList<>();
        for(Modell m : lista){
            pontok.add(m.getPontszam());
        }
        return pontok;
    }

    public int legnagyobbPontszam(List<Modell> lista){
        if (lista.isEmpty()){
            return 0;
        }
        List<Integer> pontok = kinyer(lista);
        return Collections.max(pontok);
    }

    public double atlagPontszam(List<Modell> lista){
        if (lista.isEmpty()){
            return 0;
        }
        int osszeg = 0;
        for (Modell m : lista){
            osszeg += m.getPontszam();
        }

        return (double) osszeg/ lista.size();
    }

    public List<Integer> pontotAd(List<Modell> lista, int pontszam){
        List<Integer> eredmeny = new ArrayList<>();
        for (Modell m : lista){
            eredmeny.add(m.getPontszam()+pontszam);
        }
        return eredmeny;
    }

    public List<Integer> pontotAd(List<Modell> lista){
        return pontotAd(lista, 1);
    }

    public Map<String, Integer> statisztika(List<Modell> lista){
        Map<String, Integer> map = new HashMap<>();

        for (Modell m : lista) {
            // Meghatározunk egy kategóriát (pl. "Pro" ha > 80, "Amatőr" egyébként)
            String kategoria = (m.getPontszam() >= 80) ? "Profi" : "Amatőr";

            // Itt használjuk a te logikádat: ha már benne van, növeljük, ha nincs, 1-ről indul
            map.put(kategoria, map.getOrDefault(kategoria, 0) + 1);
        }
        return map;
    }
}
