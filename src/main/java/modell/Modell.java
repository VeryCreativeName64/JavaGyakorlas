package modell;

public class Modell {
    private String jatekos;
    private int pontszam;


    public Modell(String sor) {
        String adatok[] = sor.split(",");
        this.jatekos = adatok[0].trim();
        this.pontszam = Integer.parseInt(adatok[1]);
    }

    public Modell(String jatekos, int pontszam) {
        this(jatekos+","+pontszam);
    }



    public String getJatekos() {
        return jatekos;
    }

    public int getPontszam() {
        return pontszam;
    }

    @Override
    public String toString() {
        return "Modell{" +
                "jatekos='" + jatekos + '\'' +
                ", pontszam=" + pontszam +
                '}';
    }
}
