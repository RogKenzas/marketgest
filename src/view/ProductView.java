package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import enums.TypeProduit;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class ProductView extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTable table_1;
	private JComboBox<TypeProduit> comboBox;
	private DefaultTableModel model;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductView frame = new ProductView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	
	public ProductView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 828, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Noms :");
		lblNewLabel.setBounds(21, 21, 49, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Prix :");
		lblNewLabel_1.setBounds(21, 62, 49, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Quantité :");
		lblNewLabel_1_1.setBounds(242, 62, 66, 14);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Type :");
		lblNewLabel_1_1_1.setBounds(242, 21, 49, 14);
		contentPane.add(lblNewLabel_1_1_1);
		
		textField = new JTextField();
		textField.setBounds(91, 18, 96, 20);
		contentPane.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(91, 59, 96, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(312, 59, 96, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);
		
		comboBox = new JComboBox<>(TypeProduit.values());
		comboBox.setBounds(305, 17, 103, 22);
		contentPane.add(comboBox);
		
		JButton btnNewButton = new JButton("Ajouter");
		btnNewButton.addActionListener(e -> ajouterProduit());
		btnNewButton.setBounds(21, 108, 141, 23);
		contentPane.add(btnNewButton);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 139, 814, 124);
		contentPane.add(scrollPane);
		
		model = new DefaultTableModel(
			    new Object[][] {},
			    new String[] { 
			        "ID", "Nom", "Prix HT", "TVA", "Prix TTC", 
			        "Quantité", "Pays", "Fournisseur", "Type" 
			    }
			);

		table_1 = new JTable(model);
		table_1.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mouseClicked(java.awt.event.MouseEvent e) {

		        if (e.getClickCount() == 2) {

		            int row = table_1.getSelectedRow();

		            new ProductDetailDialog(
		                ProductView.this,
		                model,
		                table_1,
		                row
		            ).setVisible(true);
		        }
		    }
		});
		contentPane.add(scrollPane);
		scrollPane.setViewportView(table_1);
		
		JLabel lblPays = new JLabel("Pays :");
		lblPays.setBounds(452, 18, 49, 14);
		contentPane.add(lblPays);
		
		textField_3 = new JTextField();
		textField_3.setText("");
		textField_3.setColumns(10);
		textField_3.setBounds(522, 15, 96, 20);
		contentPane.add(textField_3);
		
		JLabel lblTva = new JLabel("TVA");
		lblTva.setBounds(452, 65, 49, 14);
		contentPane.add(lblTva);
		
		textField_4 = new JTextField();
		textField_4.setText("");
		textField_4.setColumns(10);
		textField_4.setBounds(522, 62, 96, 20);
		contentPane.add(textField_4);
		
		JLabel lblFournisseur = new JLabel("Fournisseur :");
		lblFournisseur.setBounds(638, 18, 49, 14);
		contentPane.add(lblFournisseur);
		
		textField_5 = new JTextField();
		textField_5.setText("");
		textField_5.setColumns(10);
		textField_5.setBounds(708, 15, 96, 20);
		contentPane.add(textField_5);
		
		JButton btnSupprimer = new JButton("Supprimer");
		btnSupprimer.addActionListener(e -> supprimerProduit());
		btnSupprimer.setBounds(185, 108, 141, 23);
		contentPane.add(btnSupprimer);
		
		JButton btnNewButton_1 = new JButton("+");
		btnNewButton_1.setText("➕");
		btnNewButton_1.addActionListener(e -> ouvrirDetailsDepuisBouton());
		btnNewButton_1.setBounds(765, 108, 49, 23);
		contentPane.add(btnNewButton_1);
	
		chargerProduits();
	}
	
	private void ajouterProduit() {

	    if(!verificationChanps()) return;

	    String nom = textField.getText();
	    double prix = Double.parseDouble(textField_1.getText());
	    int quantite = Integer.parseInt(textField_2.getText());
	    double tva = Double.parseDouble(textField_4.getText());
	    String pays = textField_3.getText();
	    String fournisseur = textField_5.getText();

	    TypeProduit type = (TypeProduit) comboBox.getSelectedItem();

	    int id = model.getRowCount() + 1;

	    double prixTTC = prix * (1 + tva / 100);

	    try (FileWriter fw = new FileWriter("data/produits.txt", true);
	         BufferedWriter bw = new BufferedWriter(fw)) {

	    	bw.write(id + ";" + nom + ";" + prix + ";" + tva + ";" + prixTTC + ";" +
	    	        quantite + ";" + pays + ";" + fournisseur + ";" + type.name());
	    	bw.newLine();

	    } catch (IOException ex) {
	        ex.printStackTrace();
	    }

	    model.addRow(new Object[] {
	        id, nom, prix, tva, prixTTC, quantite, pays, fournisseur, type
	    });

	    textField.setText("");
	    textField_1.setText("");
	    textField_2.setText("");
	    textField_3.setText("");
	    textField_4.setText("");
	    textField_5.setText("");
	    comboBox.setSelectedIndex(0);
	}
	
	private boolean verificationChanps() {

	    if (textField.getText().trim().isEmpty() ||
	        textField_1.getText().trim().isEmpty() ||
	        textField_2.getText().trim().isEmpty()) {

	        javax.swing.JOptionPane.showMessageDialog(
	            this,
	            "Veuillez remplir tous les champs !",
	            "Erreur",
	            javax.swing.JOptionPane.ERROR_MESSAGE
	        );

	        return false;
	    }

	    return true;
	}
	
	private void chargerProduits() {

	    model.setRowCount(0);

	    try (BufferedReader br =
	         new BufferedReader(new FileReader("data/produits.txt"))) {

	        String line;

	        while ((line = br.readLine()) != null) {

	            String[] data = line.split(";");

	            int id = Integer.parseInt(data[0]);
	            String nom = data[1];
	            double prix = Double.parseDouble(data[2]);
	            double tva = Double.parseDouble(data[3]);
	            double prixTTC = Double.parseDouble(data[4]);
	            int quantite = Integer.parseInt(data[5]);
	            String pays = data[6];
	            String fournisseur = data[7];
	            TypeProduit type = TypeProduit.valueOf(data[8].trim());

	            model.addRow(new Object[] {
	            	    id, nom, prix, tva, prixTTC, quantite, pays, fournisseur, type
	            	});
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	private void reindexerTable() {

	    for (int i = 0; i < model.getRowCount(); i++) {
	        model.setValueAt(i + 1, i, 0);
	    }
	}
	
	private void sauvegarderDepuisTable() {

	    try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/produits.txt"))) {

	        for (int i = 0; i < model.getRowCount(); i++) {

	        	bw.write(
        		    model.getValueAt(i, 0) + ";" +
        		    model.getValueAt(i, 1) + ";" +
        		    model.getValueAt(i, 2) + ";" +
        		    model.getValueAt(i, 3) + ";" +
        		    model.getValueAt(i, 4) + ";" +
        		    model.getValueAt(i, 5) + ";" +
        		    model.getValueAt(i, 6) + ";" +
        		    model.getValueAt(i, 7) + ";" +
        		    model.getValueAt(i, 8)
	        	);

	            bw.newLine();
	        }

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	private void supprimerProduit() {

	    int selectedRow = table_1.getSelectedRow();

	    if (selectedRow == -1) {
	        javax.swing.JOptionPane.showMessageDialog(this, "Sélectionnez un produit !");
	        return;
	    }

	    model.removeRow(selectedRow);

	    reindexerTable();
	    sauvegarderDepuisTable();
	}
	
//	private void ouvrirDetails(int row) {
//
//	    if (row == -1) return;
//
//	    ProductDetailDialog dialog = new ProductDetailDialog(
//	        this,     
//	        model,    
//	        table_1,  
//	        row       
//	    );
//
//	    dialog.setVisible(true);
//	}
	
	private void ouvrirDetailsDepuisBouton() {

	    int row = table_1.getSelectedRow();

	    if (row == -1) {
	        javax.swing.JOptionPane.showMessageDialog(
	            this,
	            "Veuillez sélectionner un produit !",
	            "Attention",
	            javax.swing.JOptionPane.WARNING_MESSAGE
	        );
	        return;
	    }

	    new ProductDetailDialog(
	        this,
	        model,
	        table_1,
	        row
	    ).setVisible(true);
	}
	
}
