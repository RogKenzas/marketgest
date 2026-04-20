package view;

import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import enums.TypeProduit;

public class ProductDetailDialog extends JDialog {

    private JTextField txtNom;
    private JTextField txtPrix;
    private JTextField txtTva;
    private JTextField txtPrixTTC;
    private JTextField txtQuantite;
    private JTextField txtPays;
    private JTextField txtFournisseur;
    private JComboBox<TypeProduit> comboType;

    private int rowIndex;
    private DefaultTableModel model;
    private JTable table;

    public ProductDetailDialog(JFrame parent, DefaultTableModel model, JTable table, int rowIndex) {

        super(parent, "Détails Produit", true);

        this.model = model;
        this.table = table;
        this.rowIndex = rowIndex;

        setBounds(100, 100, 550, 450);
        getContentPane().setLayout(null);

        JLabel title = new JLabel("DETAIL PRODUIT");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(170, 10, 300, 30);
        getContentPane().add(title);

        initFields();
        loadData();

        JButton btnUpdate = new JButton("MODIFIER");
        btnUpdate.setBounds(80, 350, 120, 30);
        btnUpdate.addActionListener(e -> updateProduct());
        getContentPane().add(btnUpdate);

        JButton btnClose = new JButton("FERMER");
        btnClose.setBounds(250, 350, 120, 30);
        btnClose.addActionListener(e -> dispose());
        getContentPane().add(btnClose);
    }

    private void initFields() {

        txtNom = createField(80);
        txtPrix = createField(120);
        txtTva = createField(160);
        txtPrixTTC = createField(200);
        txtQuantite = createField(240);
        txtPays = createField(280);
        txtFournisseur = createField(320);
        comboType = new JComboBox<>(TypeProduit.values());
        comboType.setBounds(250, 320, 200, 25);
        getContentPane().add(comboType);

        

        addLabel("Nom :", 30, 80);
        addLabel("Prix :", 30, 120);
        addLabel("TVA :", 30, 160);
        addLabel("Prix TTC :", 30, 200);
        addLabel("Quantité :", 30, 240);
        addLabel("Pays :", 30, 280);
        addLabel("Fournisseur :", 30, 320);
        addLabel("Type :", 30, 360);
        addLabel("Type :", 170, 320);
    }

    private JTextField createField(int y) {
        JTextField f = new JTextField();
        f.setBounds(120, y, 120, 25);
        getContentPane().add(f);
        return f;
    }

    private void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 100, 25);
        getContentPane().add(l);
    }

    private void loadData() {

        txtNom.setText(model.getValueAt(rowIndex, 1).toString());
        txtPrix.setText(model.getValueAt(rowIndex, 2).toString());
        txtTva.setText(model.getValueAt(rowIndex, 3).toString());
        txtPrixTTC.setText(model.getValueAt(rowIndex, 4).toString());
        txtQuantite.setText(model.getValueAt(rowIndex, 5).toString());
        txtPays.setText(model.getValueAt(rowIndex, 6).toString());
        txtFournisseur.setText(model.getValueAt(rowIndex, 7).toString());
        comboType.setSelectedItem(TypeProduit.valueOf(model.getValueAt(rowIndex, 8).toString()));
    }

    private void updateProduct() {

        double prix = Double.parseDouble(txtPrix.getText());
        double tva = Double.parseDouble(txtTva.getText());

        double prixTTC = prix * (1 + tva / 100);

        model.setValueAt(txtNom.getText(), rowIndex, 1);
        model.setValueAt(prix, rowIndex, 2);
        model.setValueAt(tva, rowIndex, 3);
        model.setValueAt(prixTTC, rowIndex, 4);
        model.setValueAt(txtQuantite.getText(), rowIndex, 5);
        model.setValueAt(txtPays.getText(), rowIndex, 6);
        model.setValueAt(txtFournisseur.getText(), rowIndex, 7);
        model.setValueAt(comboType.getSelectedItem().toString(), rowIndex, 8);

        saveToFile();

        dispose();
    }

    private void saveToFile() {

        try (java.io.BufferedWriter bw =
             new java.io.BufferedWriter(new java.io.FileWriter("data/produits.txt"))) {

            for (int i = 0; i < model.getRowCount(); i++) {

                for (int j = 0; j < model.getColumnCount(); j++) {

                    bw.write(model.getValueAt(i, j).toString());

                    if (j < model.getColumnCount() - 1)
                        bw.write(";");
                }
                bw.newLine();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}