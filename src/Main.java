import java.util.Scanner;
import java.io.*;
public class Main {

    //Vectori Simona
    public static Object[] pantofi = new Object[10];
    public static Object[] ghete = new Object[10];

    public static void main(String[] args) {
        System.out.println("-------TESTARI 12-------");



        //Vectori Simona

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

        Scanner sc = new Scanner(System.in);
        System.out.println("-------TESTARI 13-------");
        //testareObiecte();
        //testareVectori();
        testareFiltrare13(sc);



        System.out.println("-------TESTARI 14-------");
        System.out.println("===== Incaltaminte =====");

        Incaltaminte i1 = new Incaltaminte();
        System.out.println("\n--- Constructor fara parametrii ---");
        System.out.println(i1);


        Incaltaminte i2 = new Incaltaminte(10, "NIKE", "PIELE", "ALB", 400.0, 42);
        System.out.println("\n--- Constructor cu parametri ---");
        System.out.println(i2);

        Incaltaminte i3 = new Incaltaminte(i2);
        System.out.println("\n--- constructor de copiere ---");
        System.out.println(i3);


        // getteri
        System.out.println("\n--- Getteri (i2) ---");
        System.out.println("Stoc: " + i2.getStoc());
        System.out.println("Marca: " + i2.getMarca());
        System.out.println("Material: " + i2.getMaterial());
        System.out.println("Culoare: " + i2.getCuloare());
        System.out.println("Pret: " + i2.getPret());
        System.out.println("Marime: " + i2.getMarime());


        System.out.println("\n--- Getteri copie (i3) ---");
        System.out.println("Stoc: " + i3.getStoc());
        System.out.println("Marca: " + i3.getMarca());
        System.out.println("Material: " + i3.getMaterial());
        System.out.println("Culoare: " + i3.getCuloare());
        System.out.println("Pret: " + i3.getPret());
        System.out.println("Marime: " + i3.getMarime());

        //setteri
        System.out.println("\n--- setteri (i3) ---");
        i3.setMarca("ADIDAS");
        System.out.println("Marca: " + i3.getMarca());
        i3.setMaterial("TEXTIL");
        System.out.println("Material: " + i3.getMaterial());
        i3.setCuloare("NEGRU");
        System.out.println("Culoare: " + i3.getCuloare());
        i3.setMarime(41);
        System.out.println("Marime: " + i3.getMarime());

        // setStoc si setPret cu exceptie
        try {
            i3.setStoc(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("ATENTIE: " + e.getMessage());
        }

        try {
            i3.setPret(-100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("ATENTIE: " + e.getMessage());
        }

        //toString
        System.out.println("--- toString ---");
        System.out.println(i1.toString()+ i2.toString()+i3.toString());


        // GheteDrumetie
        System.out.println("===== GheteDrumetie =====");

        // constructor implicit
        GheteDrumetie g1 = new GheteDrumetie();
        System.out.println("\n--- Constructor fara argumente ---");
        System.out.println(g1);

        // constructor cu parametri
        GheteDrumetie g2 = new GheteDrumetie(10, "Adidas", "Gore-Tex", "Negru", 650.0, 42,
                "Vibram", "iarna", 4, false, 1.2);
        System.out.println("\n--- Constructor cu parametri ---");
        System.out.println(g2);

        //  constructor copiere
        GheteDrumetie g3 = new GheteDrumetie(g2);
        System.out.println("\n--- constructor de copiere ---");
        System.out.println(g3);

        // setteri
        g1.setFactorAderenta("Contagrip");
        g1.setSezon("toamna");
        g1.setNumarPerechiInMagazin(7);
        g1.setExclusivOnline(false);
        g1.setGreutateTalpa(0.9);

        // getteri
        System.out.println("\n--- Getteri (g1 dupa setteri) ---");
        System.out.println("Factor aderenta: " + g1.getFactorAderenta());
        System.out.println("Sezon: " + g1.getSezon());
        System.out.println("Perechi in magazin: " + g1.getNumarPerechiInMagazin());
        System.out.println("Exclusiv online: " + g1.getExclusivOnline());
        System.out.println("Greutate talpa: " + g1.getGreutateTalpa());

        // getteri  din Incaltaminte
        System.out.println("\n--- Getteri mosteniti (g2) ---");
        System.out.println("Stoc: " + g2.getStoc());
        System.out.println("Marca: " + g2.getMarca());
        System.out.println("Material: " + g2.getMaterial());
        System.out.println("Marime: " + g2.getMarime());
        System.out.println("Culoare: " + g2.getCuloare());

        // esteDisponibil
        System.out.println("\n--- esteDisponibil ---");
        g2.esteDisponibil();
        g2.setNumarPerechiInMagazin(0);
        g2.esteDisponibil();

        GheteDrumetie g4 = new GheteDrumetie(0, "Columbia", "Piele", "Maro", 500.0, 40,
                "Omni-Grip", "vara", 0, true, 1.0);
        g4.esteDisponibil();

        // afisare
        System.out.println("\n--- afisare ---");
        g2.afisare();
        System.out.println();
        g4.afisare();

        //toString
        System.out.println("--- toString ---");
        System.out.println(g1.toString()+ g2.toString()+g3.toString()+g4.toString());


        // ================= PantofCasual =================
        System.out.println("\n\n===== PantofCasual =====");

        // constructor implicit
        PantofCasual p1 = new PantofCasual();
        System.out.println("\n--- Constructor implicit ---");
        System.out.println(p1);

        // constructor cu parametri
        PantofCasual p2 = new PantofCasual(5, "H&M", "Piele", "Maro", 350.0, 43,
                2020, true, 12, "Armani", "Italia");
        System.out.println("\n--- Constructor cu parametri ---");
        System.out.println(p2);

        // copy constructor
        PantofCasual p3 = new PantofCasual(p2);
        System.out.println("\n--- Copy constructor ---");
        System.out.println(p3);

        // setteri
        p1.setAnFabricatie(2018);
        p1.setEditieLimitata(false);
        p1.setDurataFabricatie(24);
        p1.setDesignerColaborator("");
        p1.setTaraDeOrigine("Portugalia");

        // getteri
        System.out.println("\n--- Getteri (p1 dupa setteri) ---");
        System.out.println("An fabricatie: " + p1.getAnFabricatie());
        System.out.println("Editie limitata: " + p1.getEditieLimitata());
        System.out.println("Durata fabricatie: " + p1.getDurataFabricatie() + " ore");
        System.out.println("Designer colaborator: '" + p1.getDesignerColaborator() + "'");
        System.out.println("Tara de origine: " + p1.getTaraDeOrigine());

        // getteri Incaltaminte
        System.out.println("\n--- Getteri mosteniti (p2) ---");
        System.out.println("Stoc: " + p2.getStoc());
        System.out.println("Marca: " + p2.getMarca());
        System.out.println("Material: " + p2.getMaterial());
        System.out.println("Marime: " + p2.getMarime());
        System.out.println("Culoare: " + p2.getCuloare());

        // esteDisponibil
        System.out.println("\n--- esteDisponibil ---");
        p2.esteDisponibil();
        p1.esteDisponibil();

        PantofCasual p4 = new PantofCasual(0, "Salamander", "Piele", "Negru", 400.0, 41,
                2019, false, 8, "", "Romania");
        p4.esteDisponibil();                 // stoc epuizat

        // afisare
        System.out.println("\n--- afisare ---");
        p2.afisare();
        System.out.println();
        p4.afisare();
        //toString
        System.out.println("--- toString ---");
        System.out.println(p1.toString()+ p2.toString()+p3.toString()+p4.toString());

        //Metodele de filtrare a vectorilor de tip GheteDrumetie si PantofCasual-saptamana 3
        //GHETE DRUMETIE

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

        for(int i=0;i<=9;i++)
        {
            System.out.println("PRODUSUL CU NUMARUL "+(i+1));
            ((GheteDrumetie) ghete_drumetie[i]).afisare();
        }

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

        for(int i=0;i<=9;i++)
        {
            System.out.println("PRODUSUL CU NUMARUL "+(i+1));
            ((PantofCasual) pantofi_casual[i]).afisare();
        }
        //TESTAREA METODELOR DE FILTRARE
        //GHETE DRUMETIE
        System.out.println("----FILTAREA PRODUSELOR DE TIP GHETE DE DRUMETIE----");
        //Scanner sc = new Scanner(System.in);
        System.out.println("Intoroduceti pretul maxim al produsului dorit - ");
        double pret = sc.nextDouble();
        sc.nextLine();
        System.out.println("Introduceti materialul dorit - ");
        String material = sc.nextLine();

        filtruGheteDrumetie(ghete_drumetie,pret,material);

        //PANTOFI CASUAL
        System.out.println("----FILTAREA PRODUSELOR DE TIP PANTOF CASUAL ----");
        System.out.println("Introduceti anul de fabricatie dorit- " );
        int an = sc.nextInt();
        sc.nextLine();
        System.out.println("Introduceti DESIGNER - ");
        String designer = sc.nextLine();

        filtruPantofiCasual(pantofi_casual,an,designer);


    }


    //********** Metode filtrare 13 **********
    public static void testareObiecte() {

        System.out.println("===== PAPUCI =====");

        Papuci p1 = new Papuci();
        Papuci p2 = new Papuci(25, "Crocs", "Cauciuc", "Verde", 150, 40, "De plaja", false, 1.5, true, 180);

        System.out.println("\n--- Constructor fara argumente ---");
        p1.afisare();
        System.out.println("\n--- Constructor cu toate argumentele ---");
        p2.afisare();

        System.out.println("\n--- Constructor de copiere si setteri ---");
        Papuci p3 = new Papuci(p2);
        System.out.println("Copia p3 are marca " + p3.getMarca() + " si greutatea " + p3.getGreutateGrame() + " g");
        p3.setGreutateGrame(300);
        p3.setTipPapuc("Altul");
        System.out.println("Dupa setteri, copia p3: " + p3.getGreutateGrame() + " g, tip " + p3.getTipPapuc());
        System.out.println("Originalul p2 a ramas: " + p2.getGreutateGrame() + " g, tip " + p2.getTipPapuc());

        System.out.println("\n\n===== SANDALE =====");

        Sandale s1 = new Sandale();
        Sandale s2 = new Sandale(12, "Birkenstock", "Piele", "Maro", 450, 39, "Scai", 2, 3.0, false, "Casual");

        System.out.println("\n--- Constructor fara argumente ---");
        s1.afisare();
        System.out.println("\n--- Constructor cu toate argumentele ---");
        s2.afisare();

        System.out.println("\n--- Constructor de copiere si setteri ---");
        Sandale s3 = new Sandale(s2);
        System.out.println("Copia s3 are marca " + s3.getMarca() + " si stilul " + s3.getStil());
        s3.setStil("Elegant");
        s3.setTipInchidere("Nasturi");
        System.out.println("Dupa setteri, copia s3: stil " + s3.getStil() + ", inchidere " + s3.getTipInchidere());
        System.out.println("Originalul s2 a ramas: stil " + s2.getStil() + ", inchidere " + s2.getTipInchidere());
    }

    // CREARE VECTOR PAPUCI
    public static Object[] creareVectorPapuci() {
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
        return papuci;
    }

    // CREARE VECTOR SANDALE
    public static Object[] creareVectorSandale() {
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
        return sandale;
    }

    public static void testareVectori() {
        System.out.println("\n\n===== VECTOR PAPUCI =====");
        Object[] papuci = creareVectorPapuci();
        for (int i = 0; i < papuci.length; i++) {
            System.out.println("\n*** Papucii cu numarul " + (i + 1));
            ((Papuci) papuci[i]).afisare();
        }

        System.out.println("\n\n===== VECTOR SANDALE =====");
        Object[] sandale = creareVectorSandale();
        for (int i = 0; i < sandale.length; i++) {
            System.out.println("\n*** Sandalele cu numarul " + (i + 1));
            ((Sandale) sandale[i]).afisare();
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

    public static void testareFiltrare13(Scanner sc) {
        Object[] papuci = creareVectorPapuci();
        Object[] sandale = creareVectorSandale();

        System.out.println("\n----FILTRAREA PAPUCILOR----");
        System.out.println("Introdu pretul maxim:");
        double pretMaxim = sc.nextDouble();
        sc.nextLine();
        System.out.println("Introdu tipul papucilor (De casa / De afara / De plaja / Medicinali):");
        String tip = sc.nextLine();
        filtrarePapuci(papuci, pretMaxim, tip);

        System.out.println("\n----FILTRAREA SANDALELOR----");
        System.out.println("Introdu marimea:");
        int marime = sc.nextInt();
        System.out.println("Sa fie rezistente la apa? (true/false)");
        boolean rezistenta = sc.nextBoolean();
        filtrareSandale(sandale, marime, rezistenta);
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

    // METODE DE FILTRARE 12 Simona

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
    // SCRIERE PANTOFI IN FISIER Simona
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
    // SCRIERE GHETE IN FISIER Simona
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
    // CITIRE DIN FISIER PANTOFI Simona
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
    // CITIRE DIN FISIER GHETE Simona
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
