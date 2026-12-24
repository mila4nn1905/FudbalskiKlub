package fudbalskiklub;

public class Utakmica {

    private String protivnik;
    private int nasiGolovi;
    private int njihoviGolovi;

    public Utakmica(String protivnik, int nasiGolovi, int njihoviGolovi) {
        setProtivnik(protivnik);
        setNasiGolovi(nasiGolovi);
        setNjihoviGolovi(njihoviGolovi);
    }

    public String getProtivnik() {
        return protivnik;
    }

    public void setProtivnik(String protivnik) {
        if (protivnik == null || protivnik.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime protivnika ne sme biti prazno.");
        }
        this.protivnik = protivnik;
    }

    public int getNasiGolovi() {
        return nasiGolovi;
    }

    public void setNasiGolovi(int nasiGolovi) {
        if (nasiGolovi < 0) {
            throw new IllegalArgumentException("Broj golova ne moze biti negativan.");
        }
        this.nasiGolovi = nasiGolovi;
    }

    public int getNjihoviGolovi() {
        return njihoviGolovi;
    }

    public void setNjihoviGolovi(int njihoviGolovi) {
        if (njihoviGolovi < 0) {
            throw new IllegalArgumentException("Broj golova ne moze biti negativan.");
        }
        this.njihoviGolovi = njihoviGolovi;
    }

    @Override
    public String toString() {
        return "FK Novi Sad - " + protivnik + " "
                + nasiGolovi + ":" + njihoviGolovi;
    }
}
