import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.function.Consumer;


public class InterfataGrafica extends JFrame {

    private static final Image POZA_FUNDAL = new ImageIcon("IMAGINE.jpg").getImage();

    // Un criteriu = un parametru al functiei tale de filtru
    public static class Criteriu {
        enum Tip { TEXT, INT, DOUBLE, BOOLEAN }

        final String nume;
        final Tip tip;
        final Object implicit;   // valoarea folosita cand campul ramane gol

        private Criteriu(String nume, Tip tip, Object implicit) {
            this.nume = nume;
            this.tip = tip;
            this.implicit = implicit;
        }

        public static Criteriu text(String nume, String implicit) { return new Criteriu(nume, Tip.TEXT, implicit); }
        public static Criteriu intreg(String nume, int implicit) { return new Criteriu(nume, Tip.INT, implicit); }
        public static Criteriu real(String nume, double implicit) { return new Criteriu(nume, Tip.DOUBLE, implicit); }
        public static Criteriu logic(String nume) { return new Criteriu(nume, Tip.BOOLEAN, false); }
    }

    // Un tab = titlu + vector + criteriile functiei de filtru + functia de filtru
    public static class Tab {
        final String titlu;
        final Object[] vector;
        final Criteriu[] criterii;
        final Consumer<Object[]> filtru;   // primeste valorile tipizate si apeleaza functia ta de filtru

        public Tab(String titlu, Object[] vector, Criteriu[] criterii, Consumer<Object[]> filtru) {
            this.titlu = titlu;
            this.vector = vector;
            this.criterii = criterii;
            this.filtru = filtru;
        }
    }

    public InterfataGrafica(Tab... taburi) {
        super("Magazin de incaltaminte");
        JTabbedPane panouTaburi = new JTabbedPane();
        for (Tab t : taburi) {
            panouTaburi.addTab(t.titlu, new PanouTab(t));
        }
        add(panouTaburi);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1150, 560);
        setLocationRelativeTo(null);
    }

    // Construieste cele 4 taburi (fiecare cu vectorul si functia lui de filtru din Main) si deschide fereastra.
    // In main se apeleaza doar: InterfataGrafica.deschide(pantofi, ghete, ghete_drumetie, pantofi_casual);
    public static void deschide(Object[] pantofi, Object[] ghete,
                                Object[] ghete_drumetie, Object[] pantofi_casual, Object[] papuci, Object[] sandale) {



        try {
            // 1. culorile se seteaza INAINTE de look-and-feel
            UIManager.put("control", new Color(250, 245, 235));              // fundal general (crem)
            UIManager.put("nimbusLightBackground", new Color(255, 252, 245)); // fundal campuri si zona de text
            UIManager.put("nimbusBase", new Color(92, 64, 51));              // culoarea butoanelor si taburilor (maro)
            UIManager.put("nimbusBlueGrey", new Color(190, 170, 150));       // chenare si accente
            UIManager.put("nimbusSelectionBackground", new Color(139, 90, 60)); // selectie
            UIManager.put("text", new Color(60, 40, 30));                    // text maro foarte inchis
            UIManager.put("defaultFont", new Font("Georgia", Font.PLAIN, 14)); // font cu serife

            // 2. activezi Nimbus
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // daca nu merge, ramane stilul implicit
        }

        Tab tabPantofi = new Tab("Pantofi", pantofi,
                new Criteriu[]{
                        Criteriu.real("Pret maxim", Double.MAX_VALUE),
                        Criteriu.text("Marca", "")},
                v -> Main.filtrarePantofi(pantofi, (double) v[0], (String) v[1]));

        Tab tabGhete = new Tab("Ghete", ghete,
                new Criteriu[]{
                        Criteriu.text("Tip gheata", ""),
                        Criteriu.intreg("Marime", 0),
                        Criteriu.logic("Impermeabila")},
                v -> Main.filtrareGhete(ghete, (String) v[0], (int) v[1], (boolean) v[2]));

        Tab tabPantofiCasual = new Tab("Pantofi casual", pantofi_casual,
                new Criteriu[]{
                        Criteriu.intreg("An fabricatie", 0),
                        Criteriu.text("Designer colaborator", "")},
                v -> Main.filtruPantofiCasual(pantofi_casual, (int) v[0], (String) v[1]));

        Tab tabGheteDrumetie = new Tab("Ghete drumetie", ghete_drumetie,
                new Criteriu[]{
                        Criteriu.real("Pret maxim", Double.MAX_VALUE),
                        Criteriu.text("Material", "")},
                v -> Main.filtruGheteDrumetie(ghete_drumetie, (double) v[0], (String) v[1]));

        Tab tabPapuci = new Tab("Papuci", papuci,
                new Criteriu[]{
                        Criteriu.real("Pret maxim", Double.MAX_VALUE),
                        Criteriu.text("Tip papuc", "")},
                v -> Main.filtrarePapuci(papuci, (double) v[0], (String) v[1]));

        Tab tabSandale = new Tab("Sandale", sandale,
                new Criteriu[]{
                        Criteriu.intreg("Marime", 0),
                        Criteriu.logic("Rezistente la apa")},
                v -> Main.filtrareSandale(sandale, (int) v[0], (boolean) v[1]));

        SwingUtilities.invokeLater(() ->
                new InterfataGrafica(tabPantofi, tabGhete, tabPantofiCasual, tabGheteDrumetie,tabPapuci,tabSandale).setVisible(true));
    }

    private class PanouTab extends JPanel {
        private final Tab tab;
        private final JComponent[] campuri;
        private final JTextArea zonaRezultate = new JTextArea();

        PanouTab(Tab tab) {
            super(new BorderLayout());
            this.tab = tab;

            zonaRezultate.setEditable(false);
            zonaRezultate.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

            JPanel filtre = new JPanel(new FlowLayout(FlowLayout.LEFT));
            campuri = new JComponent[tab.criterii.length];
            for (int i = 0; i < campuri.length; i++) {
                Criteriu c = tab.criterii[i];
                if (c.tip == Criteriu.Tip.BOOLEAN) {
                    campuri[i] = new JCheckBox(c.nume);
                    filtre.add(campuri[i]);
                } else {
                    JTextField tf = new JTextField(9);
                    tf.setToolTipText("Gol = valoarea implicita (" + c.implicit + ")");
                    campuri[i] = tf;
                    filtre.add(new JLabel(c.nume + ":"));
                    filtre.add(tf);
                }
            }

            JButton btnFiltreaza = new JButton("Filtreaza");
            JButton btnToate = new JButton("Afiseaza tot");
            btnFiltreaza.addActionListener(e -> filtreaza());
            btnToate.addActionListener(e -> {
                for (JComponent c : campuri) {
                    if (c instanceof JTextField) ((JTextField) c).setText("");
                    if (c instanceof JCheckBox) ((JCheckBox) c).setSelected(false);
                }
                afiseazaTot();
            });
            filtre.add(btnFiltreaza);
            filtre.add(btnToate);

            add(filtre, BorderLayout.NORTH);
            zonaRezultate.setOpaque(false);
            zonaRezultate.setBackground(new Color(0, 0, 0, 0));   // necesar cu Nimbus

            JScrollPane scroll = new JScrollPane();
            JViewport viewport = new JViewport() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.drawImage(POZA_FUNDAL, 0, 0, getWidth(), getHeight(), this);
                    g.setColor(new Color(255, 252, 245, 170));   // strat crem, ca textul sa se citeasca
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            };
            viewport.setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
            scroll.setViewport(viewport);
            scroll.setViewportView(zonaRezultate);
            scroll.setOpaque(false);
            add(scroll, BorderLayout.CENTER);

            afiseazaTot();
        }

        private void afiseazaTot() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < tab.vector.length; i++) {
                sb.append("#").append(i + 1).append("\n")
                        .append(String.valueOf(tab.vector[i]).trim()).append("\n\n");
            }
            zonaRezultate.setText(sb.toString());
            zonaRezultate.setCaretPosition(0);
        }

        // Citeste campurile, le converteste in tipul criteriului si apeleaza functia de filtru
        private void filtreaza() {
            Object[] valori = new Object[campuri.length];
            for (int i = 0; i < valori.length; i++) {
                Criteriu c = tab.criterii[i];
                try {
                    if (c.tip == Criteriu.Tip.BOOLEAN) {
                        valori[i] = ((JCheckBox) campuri[i]).isSelected();
                        continue;
                    }
                    String text = ((JTextField) campuri[i]).getText().trim();
                    if (text.isEmpty()) {
                        valori[i] = c.implicit;
                    } else if (c.tip == Criteriu.Tip.INT) {
                        valori[i] = Integer.parseInt(text);
                    } else if (c.tip == Criteriu.Tip.DOUBLE) {
                        valori[i] = Double.parseDouble(text.replace(',', '.'));
                    } else {
                        valori[i] = text;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(InterfataGrafica.this,
                            "\"" + c.nume + "\" trebuie sa fie un numar" + (c.tip == Criteriu.Tip.INT ? " intreg." : "."),
                            "Valoare invalida", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Prindem tot ce scrie functia ta de filtru cu System.out si il afisam in fereastra
            PrintStream consola = System.out;
            ByteArrayOutputStream captura = new ByteArrayOutputStream();
            System.setOut(new PrintStream(captura, true));
            try {
                tab.filtru.accept(valori);
            } catch (RuntimeException ex) {
                System.out.println("Eroare la filtrare: " + ex);
            } finally {
                System.out.flush();
                System.setOut(consola);
            }
            zonaRezultate.setText(captura.toString());
            zonaRezultate.setCaretPosition(0);
        }
    }
}