package fudbalskiklub;

public abstract class Igrac implements Statistika {

    private String ime;
    private int godine;
    private int brojDresa;
    private int golovi;

    public Igrac(String ime, int godine, int brojDresa) {
        setIme(ime);
        setGodine(godine);
        setBrojDresa(brojDresa);
        this.golovi = 0;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno.");
        }
        this.ime = ime;
    }

    public int getGodine() {
        return godine;
    }

    public void setGodine(int godine) {
        if (godine < 16 || godine > 50) {
            throw new IllegalArgumentException("Godine moraju biti izmedju 16 i 50.");
        }
        this.godine = godine;
    }

    public int getBrojDresa() {
        return brojDresa;
    }

    public void setBrojDresa(int brojDresa) {
        if (brojDresa < 1 || brojDresa > 99) {
            throw new IllegalArgumentException("Broj dresa mora biti od 1 do 99.");
        }
        this.brojDresa = brojDresa;
    }

    public int getGolovi() {
        return golovi;
    }

    public void dodajGol() {
        golovi++;
    }

    public abstract String getPozicija();

    @Override
    public void prikaziStatistiku() {
        System.out.println("Ime: " + ime);
        System.out.println("Godine: " + godine);
        System.out.println("Broj dresa: " + brojDresa);
        System.out.println("Golovi: " + golovi);
        System.out.println("Pozicija: " + getPozicija());
    }
}
