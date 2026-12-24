package fudbalskiklub;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner unos = new Scanner(System.in);

        FudbalskiKlub klub = new FudbalskiKlub("FK Novi Sad");

        klub.dodajIgraca(new Golman("Marko", 25, 1));
        klub.dodajIgraca(new OdbrambeniIgrac("Nikola", 27, 5));
        klub.dodajIgraca(new Napadac("Stefan", 23, 9));

        klub.dodajUtakmicu(new Utakmica("FK Beograd", 2, 1));
        klub.dodajUtakmicu(new Utakmica("FK Subotica", 1, 1));

        int izbor;

        do {
            System.out.println("\n--- " + klub.getNaziv() + " ---");
            System.out.println("1. Prikazi igrace");
            System.out.println("2. Dodaj gol igracu");
            System.out.println("3. Prikazi utakmice");
            System.out.println("4. Prikazi broj igraca");
            System.out.println("0. Izlaz");
            System.out.print("Izaberi opciju: ");

            izbor = unos.nextInt();

            switch (izbor) {
                case 1:
                    klub.prikaziIgrace();
                    break;

                case 2:
                    System.out.print("Unesi broj dresa igraca: ");
                    int brojDresa = unos.nextInt();
                    klub.dodajGol(brojDresa);
                    break;

                case 3:
                    klub.prikaziUtakmice();
                    break;

                case 4:
                    System.out.println("Broj igraca: " + klub.getBrojIgraca());
                    break;

                case 0:
                    System.out.println("Kraj programa.");
                    break;

                default:
                    System.out.println("Pogresan izbor.");
            }

        } while (izbor != 0);

        unos.close();
    }
}
