package fudbalskiklub;

public class Napadac extends Igrac {

    private int brojSuteva;

    public Napadac(String ime, int godine, int brojDresa) {
        super(ime, godine, brojDresa);
        this.brojSuteva = 0;
    }

    public void dodajSut() {
        brojSuteva++;
    }

    public int getBrojSuteva() {
        return brojSuteva;
    }

    @Override
    public String getPozicija() {
        return "Napad";
    }

    @Override
    public void prikaziStatistiku() {
        super.prikaziStatistiku();
        System.out.println("Broj suteva: " + brojSuteva);
    }
}
