import java.io.*;

public class Test12 {

    // VECTORII
    public static Object[] pantofi = new Object[10];
    public static Object[] ghete = new Object[10];

    public static void main(String[] args) {

        // INITIALIZARE VECTOR PANTOFI
        pantofi[0] = new Pantof();
        pantofi[1] = new Pantof(50, "Anna Cori", "Piele naturala", "Roz pudra", 330, 36, "Fara toc", "Rotund", "Casual", 0, 2);
        pantofi[2] = new Pantof((Pantof) pantofi[1]);
        pantofi[3] = new Pantof(20, "Deichmann", "Piele ecologica", "Negru", 250, 37, "Toc gros", "Patrat", "Elegant", 5, 1);
        pantofi[4] = new Pantof(15, "Zara", "Piele naturala", "Bej", 450, 38, "Toc subtire", "Ascutit", "Elegant", 8, 3);
        pantofi[5] = new Pantof(30, "CCC", "Textil", "Alb", 180, 39, "Fara toc", "Rotund", "Sport", 0, 0);
        pantofi[6] = new Pantof(12, "Guess", "Piele ecologica", "Rosu", 520, 37, "Toc cui", "Ascutit", "De ocazie", 10, 4);
        pantofi[7] = new Pantof(25, "Nike", "Textil", "Gri", 390, 40, "Fara toc", "Rotund", "Sport", 0, 2);
        pantofi[8] = new Pantof(18, "Puma", "Piele naturala", "Maro", 290, 36, "Toc mic", "Patrat", "Casual", 3, 1);
        pantofi[9] = new Pantof(10, "Reserved", "Piele ecologica", "Albastru", 210, 38, "Toc gros", "Rotund", "Casual", 4, 2);


        // INITIALIZARE VECTOR GHETE
        ghete[0] = new Gheata();
        ghete[1] = new Gheata(30, "Dr. Martens", "Piele", "Maro", 700, 38, "Cauciuc", "Iarna", "Cu blana", 2.5, true);
        ghete[2] = new Gheata((Gheata) ghete[1]);
        ghete[3] = new Gheata(20, "Timberland", "Piele naturala", "Galben", 850, 39, "Cauciuc", "Drumetie", "Textil", 3.0, true);
        ghete[4] = new Gheata(15, "Deichmann", "Piele ecologica", "Negru", 300, 37, "Sintetica", "Iarna", "Cu blana", 2.0, false);
        ghete[5] = new Gheata(25, "CCC", "Piele", "Gri", 420, 40, "Cauciuc", "Casual", "Textil", 1.5, true);
        ghete[6] = new Gheata(10, "Zara", "Piele ecologica", "Bej", 380, 36, "Sintetica", "Iarna", "Cu blana", 2.2, false);
        ghete[7] = new Gheata(18, "Salomon", "Textil", "Albastru", 650, 41, "Cauciuc", "Drumetie", "Impermeabil", 3.5, true);
        ghete[8] = new Gheata(22, "Nike", "Textil", "Alb", 500, 39, "Cauciuc", "Sport", "Textil", 1.8, true);
        ghete[9] = new Gheata(12, "Reserved", "Piele naturala", "Visiniu", 460, 38, "Sintetica", "Casual", "Cu blana", 2.7, false);


        // SCRIERE IN FISIERE
        scrierePantofi(pantofi);
        scriereGhete(ghete);


        // CITIRE DIN FISIERE
        System.out.println("\nPANTOFII CITITI DIN FISIER:");
        citireFisierP("pantofi.txt");

        System.out.println("\nGHETELE CITITE DIN FISIER:");
        citireFisierG("ghete.txt");


        // AFISARE VECTORI
        System.out.println("\nAFISARE VECTOR PANTOFI:");

        for (int i = 0; i < pantofi.length; i++) {
            ((Pantof) pantofi[i]).afisare();
        }

        System.out.println("\nAFISARE VECTOR GHETE:");

        for (int i = 0; i < ghete.length; i++) {
            ((Gheata) ghete[i]).afisare();
        }


        // PORNIRE INTERFATA GRAFICA
        new Interfata12();
    }


    // FILTRARE PANTOFI
    public static String filtrarePantofi(Object[] pantofi, double pretMaxim, String marca) {

        String rezultat = "";
        boolean gasit = false;

        for (int i = 0; i < pantofi.length; i++) {

            if (((Pantof) pantofi[i]).getPret() <= pretMaxim &&
                    ((Pantof) pantofi[i]).getMarca().equals(marca)) {

                rezultat += pantofi[i].toString() + "\n\n";
                gasit = true;
            }
        }

        if (!gasit) {
            rezultat = "Nu s-a gasit niciun pantof cu specificatiile introduse!";
        }

        return rezultat;
    }


    // FILTRARE GHETE
    public static String filtrareGhete(Object[] ghete, String tip, int marime, boolean impermeabilitate) {

        String rezultat = "";
        boolean gasit = false;

        for (int i = 0; i < ghete.length; i++) {

            if (((Gheata) ghete[i]).getTipGheata().equals(tip) &&
                    ((Gheata) ghete[i]).getMarime() == marime &&
                    ((Gheata) ghete[i]).getImpermeabila() == impermeabilitate) {

                rezultat += ghete[i].toString() + "\n\n";
                gasit = true;
            }
        }

        if (!gasit) {
            rezultat = "Nu s-a gasit nicio gheata cu specificatiile introduse!";
        }

        return rezultat;
    }


    // SCRIERE PANTOFI IN FISIER
    public static void scrierePantofi(Object[] pantofi) {

        try (PrintWriter pw = new PrintWriter(new FileWriter("pantofi.txt"))) {

            for (int i = 0; i < pantofi.length; i++) {
                pw.println(pantofi[i].toString());
            }

            System.out.println("Pantofii au fost salvati in fisier!");

        } catch (IOException e) {
            System.out.println("Eroare la scrierea in fisier!");
        }
    }


    // SCRIERE GHETE IN FISIER
    public static void scriereGhete(Object[] ghete) {

        try (PrintWriter pw = new PrintWriter(new FileWriter("ghete.txt"))) {

            for (int i = 0; i < ghete.length; i++) {
                pw.println(ghete[i].toString());
            }

            System.out.println("Ghetele au fost salvate in fisier!");

        } catch (IOException e) {
            System.out.println("Eroare la scrierea in fisier!");
        }
    }


    // CITIRE DIN FISIER PANTOFI
    public static void citireFisierP(String numeFisier) {

        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {

            String linie;

            while ((linie = br.readLine()) != null) {
                System.out.println(linie);
            }

        } catch (IOException e) {
            System.out.println("Eroare la citirea fisierului!");
        }
    }


    // CITIRE DIN FISIER GHETE
    public static void citireFisierG(String numeFisier) {

        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {

            String linie;

            while ((linie = br.readLine()) != null) {
                System.out.println(linie);
            }

        } catch (IOException e) {
            System.out.println("Eroare la citirea fisierului!");
        }
    }

}