package fudbalskiklub;

import java.util.ArrayList;
import java.util.List;

public class FudbalskiKlub {

    private String naziv;
    private List<Igrac> igraci;
    private List<Utakmica> utakmice;

    public FudbalskiKlub(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv kluba ne sme biti prazan.");
        }

        this.naziv = naziv;
        this.igraci = new ArrayList<>();
        this.utakmice = new ArrayList<>();
    }

    public String getNaziv() {
        return naziv;
    }

    public void dodajIgraca(Igrac igrac) {
        if (igrac == null) {
            throw new IllegalArgumentException("Igrac ne sme biti prazan.");
        }

        for (Igrac postojeci : igraci) {
            if (postojeci.getBrojDresa() == igrac.getBrojDresa()) {
                throw new IllegalArgumentException("Taj broj dresa je vec zauzet.");
            }
        }

        igraci.add(igrac);
    }

    public void prikaziIgrace() {
        for (Igrac igrac : igraci) {
            igrac.prikaziStatistiku();
            System.out.println("--------------------");
        }
    }

    public Igrac pronadjiIgraca(int brojDresa) {
        for (Igrac igrac : igraci) {
            if (igrac.getBrojDresa() == brojDresa) {
                return igrac;
            }
        }

        return null;
    }

    public void dodajGol(int brojDresa) {
        Igrac igrac = pronadjiIgraca(brojDresa);

        if (igrac == null) {
            System.out.println("Igrac sa tim brojem dresa ne postoji.");
        } else {
            igrac.dodajGol();
            System.out.println("Gol je dodat.");
        }
    }

    public void dodajUtakmicu(Utakmica utakmica) {
        if (utakmica == null) {
            throw new IllegalArgumentException("Utakmica ne sme biti prazna.");
        }

        utakmice.add(utakmica);
    }


    public void prikaziUtakmice() {
    for (Utakmica utakmica : utakmice) {
        System.out.println(naziv + " - " + utakmica);
    	}
    }


    public int getBrojIgraca() {
        return igraci.size();
    }
}
