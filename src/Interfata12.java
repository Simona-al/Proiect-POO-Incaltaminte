import javax.swing.*;
import java.awt.*;

public class Interfata12 extends JFrame {

    // CAMPURI PENTRU PANTOFI
    private JTextField txtPret = new JTextField(15);

    private JComboBox<String> cmbMarca = new JComboBox<>(
            new String[]{
                    "Anna Cori",
                    "Deichmann",
                    "Zara",
                    "CCC",
                    "Guess",
                    "Nike",
                    "Puma",
                    "Reserved"
            }
    );

    private JTextArea zonaRezultatePantofi = new JTextArea(10, 40);


    // CAMPURI PENTRU GHETE
    private JComboBox<String> cmbTip = new JComboBox<>(
            new String[]{
                    "Iarna",
                    "Drumetie",
                    "Casual",
                    "Sport"
            }
    );

    private JComboBox<String> cmbMarime = new JComboBox<>(
            new String[]{
                    "36", "37", "38", "39", "40", "41"
            }
    );

    private JComboBox<String> cmbImpermeabila = new JComboBox<>(
            new String[]{"Da", "Nu"}
    );

    private JTextArea zonaRezultateGhete = new JTextArea(10, 40);


    public Interfata12() {

        setTitle("Magazin de incaltaminte");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane taburi = new JTabbedPane();


        // TABUL PANTOFI
        JPanel panouPantofi = new JPanel(new BorderLayout(10, 10));

        JPanel formularPantofi = new JPanel(new GridLayout(2, 2, 10, 10));

        formularPantofi.add(new JLabel("Pret maxim:"));
        formularPantofi.add(txtPret);

        formularPantofi.add(new JLabel("Marca:"));
        formularPantofi.add(cmbMarca);

        JButton btnCautaPantofi = new JButton("Cauta pantofi");

        // CONECTAREA BUTONULUI PENTRU PANTOFI
        btnCautaPantofi.addActionListener(e -> {

            try {
                double pret = Double.parseDouble(txtPret.getText());

                String marca = cmbMarca.getSelectedItem().toString();

                String rezultat = Main.filtrarePantofi(
                        Main.pantofi, pret, marca);

                zonaRezultatePantofi.setText(rezultat);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this, "Introdu un pret valid!");
            }
        });

        JPanel panouButonPantofi = new JPanel();
        panouButonPantofi.add(btnCautaPantofi);

        zonaRezultatePantofi.setEditable(false);

        JScrollPane scrollPantofi =
                new JScrollPane(zonaRezultatePantofi);

        panouPantofi.add(formularPantofi, BorderLayout.NORTH);
        panouPantofi.add(panouButonPantofi, BorderLayout.CENTER);
        panouPantofi.add(scrollPantofi, BorderLayout.SOUTH);


        // TABUL GHETE
        JPanel panouGhete = new JPanel(new BorderLayout(10, 10));

        JPanel formularGhete = new JPanel(new GridLayout(3, 2, 10, 10));

        formularGhete.add(new JLabel("Tip gheata:"));
        formularGhete.add(cmbTip);

        formularGhete.add(new JLabel("Marime:"));
        formularGhete.add(cmbMarime);

        formularGhete.add(new JLabel("Impermeabila:"));
        formularGhete.add(cmbImpermeabila);

        JButton btnCautaGhete = new JButton("Cauta ghete");

        // CONECTAREA BUTONULUI PENTRU GHETE
        btnCautaGhete.addActionListener(e -> {

            String tip = cmbTip.getSelectedItem().toString();

            int marime = Integer.parseInt(
                    cmbMarime.getSelectedItem().toString());

            boolean impermeabila =
                    cmbImpermeabila.getSelectedItem().equals("Da");

            String rezultat = Main.filtrareGhete(
                    Main.ghete, tip, marime, impermeabila);

            zonaRezultateGhete.setText(rezultat);
        });

        JPanel panouButonGhete = new JPanel();
        panouButonGhete.add(btnCautaGhete);

        zonaRezultateGhete.setEditable(false);

        JScrollPane scrollGhete =
                new JScrollPane(zonaRezultateGhete);

        panouGhete.add(formularGhete, BorderLayout.NORTH);
        panouGhete.add(panouButonGhete, BorderLayout.CENTER);
        panouGhete.add(scrollGhete, BorderLayout.SOUTH);


        // ADAUGAREA TABURILOR
        taburi.addTab("Pantofi", panouPantofi);
        taburi.addTab("Ghete", panouGhete);

        add(taburi);

        setVisible(true);
    }


    public static void main(String[] args) {
        new Interfata12();
    }
}