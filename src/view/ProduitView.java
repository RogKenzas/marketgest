package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProduitView extends JFrame {

    JTextField txtNom, txtPrix, txtQuantite;
    JComboBox<String> comboType;
    JButton btnAjouter;
    JTable table;
    DefaultTableModel model;

    public ProduitView() {

        setTitle("Gestion des Produits");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));

        panelForm.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        panelForm.add(txtNom);

        panelForm.add(new JLabel("Prix :"));
        txtPrix = new JTextField();
        panelForm.add(txtPrix);

        panelForm.add(new JLabel("Quantité :"));
        txtQuantite = new JTextField();
        panelForm.add(txtQuantite);

        panelForm.add(new JLabel("Type :"));
        comboType = new JComboBox<>(new String[]{
                "Aliment", "Médecine", "Electronique", "Autre"
        });
        panelForm.add(comboType);

        btnAjouter = new JButton("Ajouter");
        panelForm.add(btnAjouter);

        add(panelForm, BorderLayout.NORTH);

        // ===== TABLEAU =====
        model = new DefaultTableModel();
        model.addColumn("Nom");
        model.addColumn("Prix");
        model.addColumn("Quantité");
        model.addColumn("Type");

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);

        // ===== ACTION BOUTON =====
        btnAjouter.addActionListener(e -> ajouterProduit());

        setVisible(true);
    }

    public void ajouterProduit() {
        String nom = txtNom.getText();
        String prix = txtPrix.getText();
        String quantite = txtQuantite.getText();
        String type = comboType.getSelectedItem().toString();

        model.addRow(new Object[]{nom, prix, quantite, type});

        txtNom.setText("");
        txtPrix.setText("");
        txtQuantite.setText("");
    }

    public static void main(String[] args) {
        new ProduitView();
    }
}