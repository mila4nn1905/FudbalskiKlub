package fudbalskiklub;

public class OdbrambeniIgrac extends Igrac {

    private int brojStartova;

    public OdbrambeniIgrac(String ime, int godine, int brojDresa) {
        super(ime, godine, brojDresa);
        this.brojStartova = 0;
    }

    public void dodajStart() {
        brojStartova++;
    }

    public int getBrojStartova() {
        return brojStartova;
    }

    @Override
    public String getPozicija() {
        return "Odbrana";
    }

    @Override
    public void prikaziStatistiku() {
        super.prikaziStatistiku();
        System.out.println("Broj startova: " + brojStartova);
    }
}
