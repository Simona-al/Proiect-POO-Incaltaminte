import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class Main {
    public static void main(String[] args){

        //Testare vectori
        Object[] pantofi=new Object[10];
        Object[] ghete=new Object[10];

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
//
//

        Object[] ghete_drumetie= new Object[10];
        ghete_drumetie[0] = new GheteDrumetie(10, "NIKE",   "GORE-TEX", "NEGRU",   650.0, 42, "VIBRAM",     "IARNA", 4, false, 1.2);
        ghete_drumetie[1] = new GheteDrumetie(5,  "COLUMBIA",  "PIELE",    "MARO",    500.0, 40, "OMNI-GRIP",  "VARA",  0, true,  1.0);
        ghete_drumetie[2] = new GheteDrumetie(0,  "ADIDAS",   "TEXTIL",   "GRI",     420.0, 41, "VIBRAM",     "VARA",  0, false, 0.9);
        ghete_drumetie[3] = new GheteDrumetie(8,  "QUECHUA",   "SINTETIC", "VERDE",   300.0, 43, "CONTAGRIP",  "TOAMNA", 3, false, 1.1);
        ghete_drumetie[4] = new GheteDrumetie(12, "NIKE",    "PIELE",    "MARO",    900.0, 44, "VIBRAM",     "IARNA", 6, false, 1.5);
        ghete_drumetie[5] = new GheteDrumetie(3,  "SCARPA",    "GORE-TEX", "ALBASTRU", 780.0, 39, "VIBRAM",     "TOAMNA", 0, true,  1.3);
        ghete_drumetie[6] = new GheteDrumetie(0,  "LOWA",      "PIELE",    "NEGRU",   850.0, 45, "VIBRAM",     "IARNA", 0, false, 1.4);
        ghete_drumetie[7] = new GheteDrumetie(15, "ADIDAS",  "TEXTIL",   "ROSU",    250.0, 38, "STANDARD",   "PRIMAVARA", 9, false, 0.8);
        ghete_drumetie[8] = new GheteDrumetie(7,  "THE NORTH FACE", "GORE-TEX", "PORTOCALIU", 720.0, 42, "VIBRAM", "IARNA", 0, true, 1.2);
        ghete_drumetie[9] = new GheteDrumetie(20, "DECATHLON", "SINTETIC", "NEGRU",   200.0, 41, "CONTAGRIP",  "VARA",  11, false, 0.7);

//        for(int i=0;i<=9;i++)
//        {
//            System.out.println("PRODUSUL CU NUMARUL "+(i+1));
//            ((GheteDrumetie) ghete_drumetie[i]).afisare();
//        }

        //PANTOFI CASUAL
        Object[] pantofi_casual= new Object[10];
        pantofi_casual[0] = new PantofCasual(5,  "H&M",    "PIELE",    "MARO",    350.0, 43, 2018, true,  12, "ARMANI",  "ITALIA");
        pantofi_casual[1] = new PantofCasual(0,  "GEOX",      "PIELE",    "NEGRU",   400.0, 41, 2022, false, 8,  "",        "ROMANIA");
        pantofi_casual[2] = new PantofCasual(12, "ECCO",      "PIELE",    "BEJ",     520.0, 42, 2019, false, 10, "",        "DANEMARCA");
        pantofi_casual[3] = new PantofCasual(3,  "GUCCI",     "PIELE",    "ALB",     1800.0, 40, 2018, true,  30, "GUCCI ATELIER", "ITALIA");
        pantofi_casual[4] = new PantofCasual(20, "PULL&BEAR", "TEXTIL",   "GRI",     150.0, 44, 2024, false, 3,  "",        "TURCIA");
        pantofi_casual[5] = new PantofCasual(0,  "HUGO BOSS", "PIELE",    "NEGRU",   950.0, 43, 2021, true,  18, "HUGO BOSS", "GERMANIA");
        pantofi_casual[6] = new PantofCasual(8,  "TIMBERLAND","NUBUC",    "GALBEN",  600.0, 45, 2018, false, 14, "ARMANI",        "SUA");
        pantofi_casual[7] = new PantofCasual(6,  "VANS",      "PANZA",    "ALBASTRU",300.0, 39, 2025, true,  5,  "SUPREME", "VIETNAM");
        pantofi_casual[8] = new PantofCasual(14, "TOMMY HILFIGER", "PIELE", "MARO",  450.0, 42, 2018, false, 9,  "",        "PORTUGALIA");
        pantofi_casual[9] = new PantofCasual(2,  "DR. MARTENS","PIELE",   "VISINIU", 700.0, 41, 2017, true,  16, "RICK OWENS", "ANGLIA");

        Object[] papuci = new Object[10];
        papuci[0] = new Papuci(25, "Crocs", "Cauciuc", "Verde", 150, 40, "De plaja", false, 1.5, true, 180);
        papuci[1] = new Papuci(10, "Rieker", "Lana", "Gri", 120, 38, "De casa", true, 1.0, false, 250);
        papuci[2] = new Papuci((Papuci) papuci[1]);
        papuci[3] = new Papuci(4, "Scholl", "Piele", "Bej", 280, 39, "Medicinali", false, 2.5, true, 220);
        papuci[4] = new Papuci(0, "Havaianas", "Cauciuc", "Albastru", 90, 42, "De plaja", false, 1.0, true, 120);
        papuci[5] = new Papuci(15, "Ugg", "Blana", "Roz", 450, 37, "De casa", true, 2.0, false, 300);
        papuci[6] = new Papuci(8, "Adidas", "Sintetic", "Negru", 200, 43, "De afara", false, 1.8, true, 210);
        papuci[7] = new Papuci(2, "Scholl", "Pluta", "Maro", 320, 41, "Medicinali", false, 3.0, true, 260);
        papuci[8] = new Papuci(20, "Pepco", "Textil", "Alb", 40, 36, "De casa", true, 0.8, false, 150);
        papuci[9] = new Papuci(12, "Nike", "Spuma", "Gri", 180, 44, "De afara", false, 2.2, true, 230);

        Object[] sandale = new Object[10];
        sandale[0] = new Sandale(12, "Birkenstock", "Piele", "Maro", 450, 39, "Catarama", 2, 3.0, false, "Casual");
        sandale[1] = new Sandale(8, "Teva", "Textil", "Negru", 300, 42, "Scai", 3, 2.0, true, "Sport");
        sandale[2] = new Sandale((Sandale) sandale[1]);
        sandale[3] = new Sandale(5, "Zara", "Piele ecologica", "Alb", 220, 37, "Catarama", 1, 5.0, false, "Elegant");
        sandale[4] = new Sandale(0, "Geox", "Piele", "Bej", 380, 38, "Scai", 2, 2.5, true, "Casual");
        sandale[5] = new Sandale(18, "Ipanema", "Cauciuc", "Roz", 110, 36, "Fara inchidere", 2, 1.0, true, "Plaja");
        sandale[6] = new Sandale(3, "Guess", "Piele", "Auriu", 520, 38, "Catarama", 4, 7.0, false, "Elegant");
        sandale[7] = new Sandale(9, "Salomon", "Textil", "Gri", 400, 43, "Siret", 3, 2.0, true, "Sport");
        sandale[8] = new Sandale(14, "Deichmann", "Sintetic", "Negru", 150, 40, "Scai", 2, 1.5, false, "Casual");
        sandale[9] = new Sandale(6, "Ecco", "Piele", "Maro", 480, 41, "Catarama", 3, 2.5, true, "Casual");


        scrierePapuci(papuci);
        scriereSandale(sandale);
//        citireFisier("papuci.txt");
//        citireFisier("sandale.txt");


        scrierePantofiCasual(pantofi_casual);
        scriereGheteDrumetie(ghete_drumetie);
//        citireFisier("pantofi_casual.txt");
//        citireFisier("ghete_drumetie.txt");


        //        INTERFATA - IN MAIN


       InterfataGrafica.deschide(pantofi, ghete, ghete_drumetie, pantofi_casual,papuci,sandale);
//        for(int i=0;i<=9;i++)
//        {
//            System.out.println("PRODUSUL CU NUMARUL "+(i+1));
//            ((PantofCasual) pantofi_casual[i]).afisare();
//        }
//        //TESTAREA METODELOR DE FILTRARE
//        //GHETE DRUMETIE
//        System.out.println("----FILTAREA PRODUSELOR DE TIP GHETE DE DRUMETIE----");
//        //Scanner sc = new Scanner(System.in);
//        System.out.println("Intoroduceti pretul maxim al produsului dorit - ");
//        double pret = sc.nextDouble();
//        sc.nextLine();
//        System.out.println("Introduceti materialul dorit - ");
//        String material = sc.nextLine();
//
//        filtruGheteDrumetie(ghete_drumetie,pret,material);
//
//        //PANTOFI CASUAL
//        System.out.println("----FILTAREA PRODUSELOR DE TIP PANTOF CASUAL ----");
//        System.out.println("Introduceti anul de fabricatie dorit- " );
//        int an = sc.nextInt();
//        sc.nextLine();
//        System.out.println("Introduceti DESIGNER - ");
//        String designer = sc.nextLine();
//
//        filtruPantofiCasual(pantofi_casual,an,designer);



    }

    //Metode de filtrare 12
    public static void filtrarePantofi(Object[] pantofi, double pretMaxim, String marca){
        boolean gasit=false;
        for(int i=0;i<pantofi.length;i++){

            if( ((Pantof)pantofi[i]).getPret()<=pretMaxim && ((Pantof) pantofi[i]).getMarca().equals(marca)){

                ((Pantof) pantofi[i]).afisare();
                gasit=true;
            }
        }
        if(gasit==false){System.out.println("Nu s-a gasit niciun pantof cu specificatiile introduse!");}

    }

    public static void filtrareGhete(Object[] ghete, String tip, int marime, boolean impermeabilitate){
        boolean gasit=false;
        for(int i=0;i<ghete.length;i++){
            if( ((Gheata) ghete[i]).getTipGheata().equals(tip) && ((Gheata) ghete[i]).getMarime()==marime && ((Gheata) ghete[i]).getImpermeabila()==impermeabilitate){

                ((Gheata) ghete[i]).afisare();
                gasit=true;
            }
        }
        if(gasit==false){System.out.println("Nu s-a gasit nicio gheata cu specificatiile introduse!");}
    }




    //Metode de filtrare 14
    //METODA FILTRARE VECTOR PANTOFI-CASUAL
    public static void filtruPantofiCasual(Object[] o,int an,String colaborator)
    {
        int contor=0;
        for(int i = 0;i<o.length;i++)
        {

            if ((an == ((PantofCasual)o[i]).getAnFabricatie()) && (colaborator.equalsIgnoreCase(((PantofCasual)o[i]).getDesignerColaborator())))
            {
                ((PantofCasual)o[i]).afisare();
                contor++;
            }
        }
        if(contor != 0){
            System.out.println("Au fost gasite "+contor+" perechi de pantofi casual care se potrivesc cerinelor alese");
        }else
            System.out.println("NU exita pantofi casual care sa indeplineasca cerintele precizate!!!");
    }

    //METODA FILTRARE VECTOR GHETE DRUMETIE

    public static void filtruGheteDrumetie(Object[] o,double p,String material)
    { int contor =0;
        for(int i = 0;i<o.length; i++)
        {
            if ((p >= ((GheteDrumetie) o[i]).getPret() )&& (material.equalsIgnoreCase(((GheteDrumetie)o[i]).getMaterial())))
            {
                ((GheteDrumetie)o[i]).afisare();
                contor++;

            }
        }
        if(contor!=0){
            System.out.println("Au fost gasite "+contor+" perechi de ghete de drumetie care indeplinesc criteriile alese.");
        }else
        {
            System.out.println("NU exista ghete de drumetie cu specificatiile alese");
        }
    }

    public static void citireFisier(String numeFisier) {
        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                System.out.println(linie);
            }
        } catch (IOException e) {
            System.out.println("Eroare la citirea fisierului!");
        }
    }

    // SCRIERE IN FISIER PANTOFI CASUAL
    public static void scrierePantofiCasual(Object[] pantofiCasual) {

        try (PrintWriter pw = new PrintWriter(new FileWriter("pantofi_casual.txt"))) {

            for (int i = 0; i < pantofiCasual.length; i++) {
                pw.println(pantofiCasual[i].toString());
            }

            System.out.println("Pantofii casual au fost salvati in fisier!");

        } catch (IOException e) {
            System.out.println("Eroare la scrierea in fisier!");
        }
    }

    // SCRIERE IN FISIER GHETE DRUMETIE
    public static void scriereGheteDrumetie(Object[] gheteDrumetie) {

        try (PrintWriter pw = new PrintWriter(new FileWriter("ghete_drumetie.txt"))) {

            for (int i = 0; i < gheteDrumetie.length; i++) {
                pw.println(gheteDrumetie[i].toString());
            }

            System.out.println("Ghetele de drumetie au fost salvate in fisier!");

        } catch (IOException e) {
            System.out.println("Eroare la scrierea in fisier!");

        }
    }


    public static void filtrarePapuci(Object[] papuci, double pretMaxim, String tip) {
        boolean gasit = false;
        for (int i = 0; i < papuci.length; i++) {
            Papuci p = (Papuci) papuci[i];
            if (p.getPret() <= pretMaxim && p.getTipPapuc().equalsIgnoreCase(tip)) {
                p.afisare();
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Nu s-au gasit papuci care sa indeplineasca conditiile introduse!");
        }
    }

    public static void filtrareSandale(Object[] sandale, int marime, boolean rezistentaApa) {
        boolean gasit = false;
        for (int i = 0; i < sandale.length; i++) {
            Sandale s = (Sandale) sandale[i];
            if (s.getMarime() == marime && s.getRezistentApa() == rezistentaApa) {
                s.afisare();
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Nu s-au gasit sandale care sa indeplineasca conditiile introduse!");
        }
    }

    public static void scrierePapuci(Object[] papuci) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("papuci.txt"))) {
            for (int i = 0; i < papuci.length; i++) {
                pw.println(papuci[i].toString());
            }
            System.out.println("Papucii au fost salvati in fisier!");
        } catch (IOException e) {
            System.out.println("Eroare la scrierea in fisierul papuci.txt!");
        }
    }

    public static void scriereSandale(Object[] sandale) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("sandale.txt"))) {
            for (int i = 0; i < sandale.length; i++) {
                pw.println(sandale[i].toString());
            }
            System.out.println("Sandalele au fost salvate in fisier!");
        } catch (IOException e) {
            System.out.println("Eroare la scrierea in fisierul sandale.txt!");
        }
    }
}
