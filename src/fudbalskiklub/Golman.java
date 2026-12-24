package fudbalskiklub;

public class Golman extends Igrac {

    private int brojOdbrana;

    public Golman(String ime, int godine, int brojDresa) {
        super(ime, godine, brojDresa);
        this.brojOdbrana = 0;
    }

    public void dodajOdbranu() {
        brojOdbrana++;
    }

    public int getBrojOdbrana() {
        return brojOdbrana;
    }

    @Override
    public String getPozicija() {
        return "Golman";
    }

    @Override
    public void prikaziStatistiku() {
        super.prikaziStatistiku();
        System.out.println("Broj odbrana: " + brojOdbrana);
    }
}
