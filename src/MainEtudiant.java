import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.text.Document;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.sql.Statement;



public class MainEtudiant extends javax.swing.JFrame {
    public MainEtudiant() {
        setTitle("Gestion etudiant");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setSize(1300, 800);
        setVisible(true);
        setLayout(null);
        setLocationRelativeTo(null);
        Color monCouleur = new Color(5, 23, 66);
        this.getContentPane().setBackground(monCouleur);

        PanelArrondi menu = new PanelArrondi(10);

        menu.setBackground(new Color(10, 10, 30));
        menu.setBounds(7, 7, 90, 750);
        menu.setLayout(null);
        menu.setVisible(true);
        add(menu);
        //bouton menu en guise icones

        PanelArrondi acceuil = new PanelArrondi(35) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon iconAcceuil = new ImageIcon("src\\icones\\Home ogi.png");
                g.drawImage(iconAcceuil.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        acceuil.setBounds(28, 250, 35, 35);
        acceuil.setToolTipText("Acceuil");
        menu.add(acceuil);
        PanelArrondi etudiant = new PanelArrondi(35) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon iconAcceuil = new ImageIcon("src\\icones\\Studying.png");
                g.drawImage(iconAcceuil.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        etudiant.setBounds(28, 300, 35, 35);
        etudiant.setToolTipText("Etudiant");
        menu.add(etudiant);
        PanelArrondi cours = new PanelArrondi(35) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon iconAcceuil = new ImageIcon("src\\icones\\Accounting.png");
                g.drawImage(iconAcceuil.getImage(), 0, 0, getWidth(), getHeight(), this);

            }
        };
        cours.setBounds(28, 350, 35, 35);
        cours.setToolTipText("Cours");
        menu.add(cours);
        PanelArrondi deconnexion = new PanelArrondi(35) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon iconAcceuil = new ImageIcon("src\\icones\\Cancel ogi.png");
                g.drawImage(iconAcceuil.getImage(), 0, 0, getWidth(), getHeight(), this);

            }
        };
        deconnexion.setBounds(28, 400, 35, 35);
        deconnexion.setToolTipText("Deconnexion");
        menu.add(deconnexion);
        // les titre gestion etudiants
        PanelArrondi ContourTitreGe = new PanelArrondi(10);
        ContourTitreGe.setBackground(new Color(10, 10, 30));
        ContourTitreGe.setBounds(103, 7, 1175, 50);
        ContourTitreGe.setLayout(null);

        add(ContourTitreGe);
        JLabel gestiionEtudiant = new JLabel("GESTION DES ETUDIANTS");
        gestiionEtudiant.setFont(new Font("Arial", Font.BOLD, 20));
        gestiionEtudiant.setForeground(Color.white);
        gestiionEtudiant.setBounds(430, 10, 300, 20);
        gestiionEtudiant.setVisible(true);
        ContourTitreGe.add(gestiionEtudiant);
//*******************************************************************************************************
//        GESTION ETUDIANT ACCEUIL
        PanelArrondi contourAcceuil = new PanelArrondi(10);
        contourAcceuil.setBackground(new Color(10, 10, 30));
        contourAcceuil.setBounds(103, 63, 1175, 693);
        contourAcceuil.setForeground(new Color(255, 255, 255));
        contourAcceuil.setLayout(null);
        contourAcceuil.setVisible(false);
        add(contourAcceuil);
        add(menu);


        PanelArrondi iconemenuPanel = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon logoAcc = new ImageIcon("src\\icones\\Menu ogi.png");
                super.paintComponent(g);
                g.drawImage(logoAcc.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconemenuPanel.setBounds(10, 10, 32, 32);
        iconemenuPanel.setToolTipText("Menu");
        contourAcceuil.add(iconemenuPanel);
        PanelArrondi iconeajoutermembre = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon logoAcc = new ImageIcon("src\\icones\\plus ogi.png");
                super.paintComponent(g);
                g.drawImage(logoAcc.getImage(), 0, 0, getWidth(), getHeight(), this);

            }
        };
        iconeajoutermembre.setBounds(50, 10, 32, 32);
        iconeajoutermembre.setToolTipText("Ajouter");
        contourAcceuil.add(iconeajoutermembre);
        PanelArrondi iconeRestartPanelMembre = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Synchronize ogi.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeRestartPanelMembre.setBounds(90, 10, 32, 32);
        iconeRestartPanelMembre.setToolTipText("Actualiser");
        contourAcceuil.add(iconeRestartPanelMembre);
        PanelArrondi iconeVisualiser = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Eye.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeVisualiser.setBounds(130, 10, 32, 32);
        iconeVisualiser.setToolTipText("Visualiser");
        contourAcceuil.add(iconeVisualiser);
        PanelArrondi iconeModifier = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Available Updates.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeModifier.setBounds(170, 10, 32, 32);
        iconeModifier.setToolTipText("Modifier");
        contourAcceuil.add(iconeModifier);
        PanelArrondi iconeSupprimer = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Delete ogi.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeSupprimer.setBounds(210, 10, 32, 32);
        iconeSupprimer.setToolTipText("Supprimer");
        contourAcceuil.add(iconeSupprimer);
        JTextField recherche = new JTextField("Recherche....", 15);
        recherche.setBounds(935, 10, 200, 28);
        recherche.setFont(new Font("Arial", Font.BOLD, 12));
        recherche.setForeground(Color.GRAY);
        recherche.setText("Recherche...");
        recherche.setBorder(new RoundedBorder(5));
        recherche.setFocusable(false);
        contourAcceuil.add(recherche);
        recherche.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                recherche.setFocusable(true);
                if (recherche.getText().equals("Recherche...")) {
                    recherche.setText("");
                    recherche.setForeground(Color.BLACK);
                }


                super.mouseClicked(e);
            }

            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);

            }
        });

        PanelArrondi iconeRecherche = new PanelArrondi(30) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Search ogi.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeRecherche.setBounds(1140, 10, 30, 30);
        iconeRecherche.setToolTipText("Rechercher");
        iconeRecherche.setBackground(new Color(10, 10, 30));
        iconeRecherche.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contourAcceuil.add(iconeRecherche);


        PanelArrondi AjouteEtudiant = new PanelArrondi(32);
        AjouteEtudiant.setBackground(new Color(11, 35, 89));
        AjouteEtudiant.setBounds(360, 30, 400, 450);
        AjouteEtudiant.setLayout(null);
        // AjouteEtudiant.setToolTipText("Ajoute");
        AjouteEtudiant.setVisible(false);
        contourAcceuil.add(AjouteEtudiant);

        PanelArrondi ajouterEtudiantTitre = new PanelArrondi(15);
        ajouterEtudiantTitre.setBackground(new Color(10, 10, 30));
        ajouterEtudiantTitre.setBounds(7, 7, 382, 50);
        ajouterEtudiantTitre.setLayout(new GridLayout(1, 1));
        AjouteEtudiant.add(ajouterEtudiantTitre);
        //titre ajouter etudiant a l'interieur

        JLabel titre = new JLabel("Ajouter Etudiant");
        titre.setFont(new Font("Arial", Font.BOLD, 14));
        titre.setForeground(Color.white);
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        titre.setVerticalAlignment(SwingConstants.CENTER);
        ajouterEtudiantTitre.add(titre);
        contourAcceuil.add(AjouteEtudiant);

//***************************************************************************************************************
        BoutonArrondi boutonAjouterEtu = new BoutonArrondi("Ajouter", 15);
        boutonAjouterEtu.setBackground(new Color(10, 10, 30));
        boutonAjouterEtu.setBounds(120, 390, 150, 35);
        boutonAjouterEtu.setForeground(Color.white);
        boutonAjouterEtu.setToolTipText("Ajouter");
        AjouteEtudiant.add(boutonAjouterEtu);


        JLabel labelnom = new JLabel("Nom :");
        labelnom.setFont(new Font("Arial", Font.BOLD, 14));
        labelnom.setForeground(Color.white);
        labelnom.setBounds(95, 100, 150, 30);
        AjouteEtudiant.add(labelnom);

        JTextField nom = new JTextField();
        nom.setFont(new Font("Arial", Font.BOLD, 14));
        nom.setForeground(Color.black);
        nom.setBounds(95, 130, 200, 30);
        nom.setBorder(new RoundedBorder(5));
        nom.setName(nom.getText());
        AjouteEtudiant.add(nom);

        JLabel labelpostnom = new JLabel("Postnom :");
        labelpostnom.setFont(new Font("Arial", Font.BOLD, 14));
        labelpostnom.setForeground(Color.white);
        labelpostnom.setBounds(95, 160, 150, 30);
        AjouteEtudiant.add(labelpostnom);

        JTextField postnom = new JTextField();
        postnom.setFont(new Font("Arial", Font.BOLD, 14));
        postnom.setForeground(Color.black);
        postnom.setName(postnom.getText());
        postnom.setBounds(95, 190, 200, 30);
        postnom.setBorder(new RoundedBorder(5));
        AjouteEtudiant.add(postnom);

        JLabel labelprenom = new JLabel("Prenom :");
        labelprenom.setFont(new Font("Arial", Font.BOLD, 14));
        labelprenom.setForeground(Color.white);
        labelprenom.setBounds(95, 220, 150, 30);
        AjouteEtudiant.add(labelprenom);

        JTextField prenom = new JTextField();
        prenom.setFont(new Font("Arial", Font.BOLD, 14));
        prenom.setForeground(Color.black);
        prenom.setName(prenom.getText());
        prenom.setBounds(95, 250, 200, 30);
        prenom.setBorder(new RoundedBorder(5));
        AjouteEtudiant.add(prenom);

        JLabel labelage = new JLabel("Age :");
        labelage.setFont(new Font("Arial", Font.BOLD, 14));
        labelage.setForeground(Color.white);
        labelage.setBounds(95, 280, 150, 30);
        AjouteEtudiant.add(labelage);

        JTextField age = new JTextField();
        age.setFont(new Font("Arial", Font.BOLD, 14));
        age.setForeground(Color.black);
        age.setName(age.getText());
        age.setBounds(95, 310, 200, 30);
        age.setBorder(new RoundedBorder(5));
        AjouteEtudiant.add(age);

        //*********************************************************************************************************


        iconeajoutermembre.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                AjouteEtudiant.setVisible(true);
            }
        });
        contourAcceuil.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                AjouteEtudiant.setVisible(false);
            }
        });
        deconnexion.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                Connexion conn = new Connexion();
                dispose();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
                deconnexion.setForeground(Color.white);
                deconnexion.setBackground(Color.black);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                deconnexion.setBackground(Color.white);
            }
        });
        String[] listeEtudiant = {"ID", "Nom", "Postnom", "Prenom", "Age"};
        DefaultTableModel model = new DefaultTableModel(listeEtudiant, 0);

        JTable table = new JTable(model);
        table.putClientProperty(1, "id_etudiant");
        table.putClientProperty(2, "nom");
        table.putClientProperty(3, "postnom");
        table.putClientProperty(4, "prenom");
        table.putClientProperty(5, "age");
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(200, 130, 800, 300); // Position et taille
        table.setBackground(new Color(5, 23, 66));
        table.setForeground(Color.lightGray);
        table.setSelectionBackground(new Color(61, 64, 152)); // fond de sélection
        table.setSelectionForeground(Color.WHITE); // texte sélectionné
        JTableHeader header = table.getTableHeader();
        header.setBackground(Color.BLACK);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 14));
        table.setVisible(true);
        table.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contourAcceuil.add(scrollPane);


        boutonAjouterEtu.addActionListener(e -> {
            DataBase.CreateEtudiant();
            DataBase.AjouterEtudiant(nom.getText(), postnom.getText(), prenom.getText(), Integer.parseInt(age.getText()));
            JOptionPane.showConfirmDialog(new JOptionPane(JOptionPane.INFORMATION_MESSAGE), "Voulez-vous Ajouter cet(te) Etudiant(e)...?");
            ResultSet rs = DataBase.afficherEtudiant();
            DefaultTableModel model1 = (DefaultTableModel) table.getModel();
            model1.setRowCount(0);

            try {

                while (rs.next()) {
                    Object[] row = {
                            rs.getInt("id_etudiant"),
                            rs.getString("nom"),
                            rs.getString("postnom"),
                            rs.getString("prenom"),
                            rs.getInt("age")

                    };
                    model1.addRow(row);


                }
                nom.setText("");
                prenom.setText("");
                postnom.setText("");
                age.setText("");
                JOptionPane.showMessageDialog(new JOptionPane(JOptionPane.OK_OPTION), "Etudiant(e) Ajouté(e) avec succès !");
                AjouteEtudiant.setVisible(false);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);

            }
        });


        iconeRestartPanelMembre.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                ResultSet rs = DataBase.afficherEtudiant();
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0);

                try {

                    while (rs.next()) {
                        Object[] row = {
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("prenom"),
                                rs.getInt("age")

                        };
                        model.addRow(row);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        iconeVisualiser.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                ResultSet rs = DataBase.afficherEtudiant();
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0);

                try {

                    while (rs.next()) {
                        Object[] row = {
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("prenom"),
                                rs.getInt("age")

                        };
                        model.addRow(row);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

            }
        });
        iconeSupprimer.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                int id = Integer.parseInt(table.getValueAt(selectedRow, 0).toString());
                DataBase.EffacerEtudiant(id);
                JOptionPane.showConfirmDialog(new JOptionPane(), "Voulez-Vous Supprimer cet(te) Etudiant...?");
                ResultSet rs = DataBase.afficherEtudiant();
                JOptionPane.showMessageDialog(new JOptionPane(), "Etudiant Enregistré(e) avec succès");
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0);

                try {

                    while (rs.next()) {
                        Object[] row = {
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("prenom"),
                                rs.getInt("age")

                        };
                        model.addRow(row);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

            }
        });

        DefaultTableModel defaultTableModel = new DefaultTableModel(listeEtudiant, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return super.isCellEditable(row, column);
            }
        };
        iconeModifier.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                int selectRow = table.getSelectedRow();
                if (selectRow != -1) {
                    int id = Integer.parseInt(table.getValueAt(selectRow, 0).toString());
                    String nom = table.getValueAt(selectRow, 1).toString();
                    String postnom = table.getValueAt(selectRow, 2).toString();
                    String prenom = table.getValueAt(selectRow, 3).toString();
                    int age = Integer.parseInt(table.getValueAt(selectRow, 4).toString());
                    JOptionPane.showConfirmDialog(new JOptionPane(), "Voulez-Vous Modifier L'Etudiant(e)...?");
                    DataBase.modifierEtudiant(id, nom, postnom, prenom, age);
                    JOptionPane.showMessageDialog(new JOptionPane(), "Etudiant Modifié(e) avec succès");
                } else {
                    JOptionPane.showMessageDialog(new JOptionPane(), "Veuillez Selection toute une ligne pour modifier !");
                }
            }
        });


        iconeRecherche.addMouseListener(new MouseAdapter() {
            DefaultTableModel model = (DefaultTableModel) table.getModel();

            public void mouseClicked(MouseEvent e) {
                String search = recherche.getText().trim();

                if (search.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Veuillez Entrez un nom pour Rechercher   !");
                    return;
                }
                model.setRowCount(0);
                String query = "SELECT * from etudiant WHERE nom LIKE? OR prenom LIKE?";

                try (Connection conn = DataBase.connect();
                     PreparedStatement pst = conn.prepareStatement(query);) {
                    String param = "%" + search + "%";
                    pst.setString(1, param);
                    pst.setString(2, param);


                    ResultSet rs = pst.executeQuery();
                    boolean Trouve = false;
                    while (rs.next()) {
                        Trouve = true;
                        Object[] row = {
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("prenom"),
                                rs.getInt("age")

                        };
                        model.addRow(row);
                    }
                    if (!Trouve) {
                        JOptionPane.showMessageDialog(new JOptionPane(), "Aucun Etudiant(e) trouvé(e) du nom contenant :  " + search + " !");
                        return;
                    }


                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(new JOptionPane(), "Erreur de Recherche !");
                }
            }
        });

        recherche.getDocument().addDocumentListener(new DocumentListener() {


            @Override
            public void insertUpdate(DocumentEvent e) {
                recherche();
            }


            @Override
            public void removeUpdate(DocumentEvent e) {
                recherche();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                recherche();
            }

            private void recherche() {

                String search = recherche.getText().trim();
                model.setRowCount(0);
                String query = "SELECT * from etudiant WHERE nom LIKE? OR prenom LIKE?";
                addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {
                        recherche.setFocusable(true);
                        recherche.setText("");
                        recherche.setForeground(Color.BLACK);
                        super.mouseClicked(e);

                    }
                });
                try (Connection conn = DataBase.connect();
                     PreparedStatement pst = conn.prepareStatement(query);) {
                    String param = "%" + search + "%";
                    pst.setString(1, param);
                    pst.setString(2, param);


                    ResultSet rs = pst.executeQuery();
                    boolean Trouve = false;
                    while (rs.next()) {
                        Trouve = true;
                        Object[] row = {
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("prenom"),
                                rs.getInt("age")

                        };
                        model.addRow(row);
                    }
                    if (!Trouve) {
                        JOptionPane.showMessageDialog(new JOptionPane(), "Aucun Etudiant(e) trouvé(e) du nom contenant :  " + search + " !");
                        return;
                    }


                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(new JOptionPane(), "Erreur de Recherche !");
                }
            }

        });

        PanelArrondi debutAcceuiil = new PanelArrondi(15);
        debutAcceuiil.setBackground(new Color(10, 10, 30));
        debutAcceuiil.setBounds(103, 63, 1175, 693);
        debutAcceuiil.setForeground(new Color(255, 255, 255));
        debutAcceuiil.setLayout(null);
        debutAcceuiil.setVisible(true);
        add(debutAcceuiil);


// *********************************************************************************************************************************************
//          GESTION ETUDIANT COURS
        PanelArrondi contourCours = new PanelArrondi(10);
        contourCours.setBackground(new Color(10, 10, 30));
        contourCours.setBounds(103, 63, 1175, 693);
        contourCours.setForeground(new Color(255, 255, 255));
        contourCours.setLayout(null);
        contourCours.setVisible(false);
        add(contourCours);
        add(menu);
        PanelArrondi iconemenuPanelCours = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon logoAcc = new ImageIcon("src\\icones\\Menu ogi.png");
                super.paintComponent(g);
                g.drawImage(logoAcc.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconemenuPanelCours.setBounds(10, 10, 32, 32);
        iconemenuPanelCours.setToolTipText("Menu");
        contourCours.add(iconemenuPanelCours);
        PanelArrondi iconeajouteEtuCours = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon logoAcc = new ImageIcon("src\\icones\\plus ogi.png");
                super.paintComponent(g);
                g.drawImage(logoAcc.getImage(), 0, 0, getWidth(), getHeight(), this);

            }
        };
        iconeajouteEtuCours.setBounds(50, 10, 32, 32);
        iconeajouteEtuCours.setToolTipText("Ajouter");
        contourCours.add(iconeajouteEtuCours);
        PanelArrondi iconeRestartPanelEtuCours = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Synchronize ogi.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeRestartPanelEtuCours.setBounds(90, 10, 32, 32);
        iconeRestartPanelEtuCours.setToolTipText("Actualiser");
        contourCours.add(iconeRestartPanelEtuCours);
        PanelArrondi iconeVisualiserCours = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Eye.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeVisualiserCours.setBounds(130, 10, 32, 32);
        iconeVisualiserCours.setToolTipText("Visualiser");
        contourCours.add(iconeVisualiserCours);
        PanelArrondi iconeModifierCours = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Available Updates.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeModifierCours.setBounds(170, 10, 32, 32);
        iconeModifierCours.setToolTipText("Modifier");
        contourCours.add(iconeModifierCours);
        PanelArrondi iconeSupprimerCours = new PanelArrondi(32) {
            protected void paintComponent(Graphics g) {
                ImageIcon restart = new ImageIcon("src\\icones\\Delete ogi.png");
                super.paintComponent(g);
                g.drawImage(restart.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        iconeSupprimerCours.setBounds(210, 10, 32, 32);
        iconeSupprimerCours.setToolTipText("Supprimer");
        contourCours.add(iconeSupprimerCours);
        JTextField rechercheCours = new JTextField("Recherche....", 15);
        rechercheCours.setBounds(935, 10, 200, 28);
        rechercheCours.setFont(new Font("Arial", Font.BOLD, 12));
        rechercheCours.setForeground(Color.GRAY);
        rechercheCours.setText("Recherche...");
        rechercheCours.setBorder(new RoundedBorder(5));
        rechercheCours.setFocusable(false);
        contourCours.add(rechercheCours);

        rechercheCours.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                rechercheCours.setFocusable(true);
                if (rechercheCours.getText().equals("Recherche...")) {
                    rechercheCours.setText("");
                    rechercheCours.setForeground(Color.BLACK);
                }


                super.mouseClicked(e);
            }
        });
        etudiant.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                etudiant.setBackground(Color.BLACK);
                cours.setBackground(Color.white);
                acceuil.setBackground(Color.white);
                debutAcceuiil.setVisible(false);
                contourAcceuil.setVisible(true);
                contourCours.setFocusable(false);
                super.mouseClicked(e);
                ResultSet rs = DataBase.afficherEtudiant();
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0);

                try {

                    while (rs.next()) {
                        Object[] row = {
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("prenom"),
                                rs.getInt("age")

                        };
                        model.addRow(row);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

            }
        });
        cours.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cours.setBackground(Color.BLACK);
                etudiant.setBackground(Color.white);
                acceuil.setBackground(Color.white);
                contourCours.setVisible(true);
                contourAcceuil.setVisible(false);
                debutAcceuiil.setVisible(false);


                super.mouseClicked(e);
            }
        });
        acceuil.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                debutAcceuiil.setVisible(true);
                contourCours.setVisible(false);
                contourAcceuil.setVisible(false);
                acceuil.setBackground(Color.BLACK);
                cours.setBackground(Color.white);
                etudiant.setBackground(Color.white);
                afficherChar(debutAcceuiil);
                super.mouseClicked(e);
            }
        });
        PanelArrondi AjouteEtudiantCours = new PanelArrondi(32);
        AjouteEtudiantCours.setBackground(new Color(11, 35, 89));
        AjouteEtudiantCours.setBounds(360, 30, 400, 450);
        AjouteEtudiantCours.setLayout(null);
        // AjouteEtudiant.setToolTipText("Ajoute");
        AjouteEtudiantCours.setVisible(false);
        contourCours.add(AjouteEtudiantCours);

        PanelArrondi ajouterEtudiantTitreCours = new PanelArrondi(15);
        ajouterEtudiantTitreCours.setBackground(new Color(10, 10, 30));
        ajouterEtudiantTitreCours.setBounds(7, 7, 382, 50);
        ajouterEtudiantTitreCours.setLayout(new GridLayout(1, 1));
        AjouteEtudiantCours.add(ajouterEtudiantTitreCours);
        //titre ajouter etudiant a l'interieur

        JLabel titreCours = new JLabel("Ajouter Le Cours");
        titreCours.setFont(new Font("Arial", Font.BOLD, 14));
        titreCours.setForeground(Color.white);
        titreCours.setHorizontalAlignment(SwingConstants.CENTER);
        titreCours.setVerticalAlignment(SwingConstants.CENTER);
        ajouterEtudiantTitreCours.add(titreCours);
        contourCours.add(AjouteEtudiantCours);

//***************************************************************************************************************
        BoutonArrondi boutonAjouterCours = new BoutonArrondi("Ajouter", 15);
        boutonAjouterCours.setBackground(new Color(10, 10, 30));
        boutonAjouterCours.setBounds(120, 390, 150, 35);
        boutonAjouterCours.setForeground(Color.white);
        boutonAjouterCours.setToolTipText("Ajouter");
        AjouteEtudiantCours.add(boutonAjouterCours);


        JLabel labelidCours = new JLabel("ID_etudiant :");
        labelidCours.setFont(new Font("Arial", Font.BOLD, 14));
        labelidCours.setForeground(Color.white);
        labelidCours.setBounds(95, 100, 150, 30);
        AjouteEtudiantCours.add(labelidCours);

        JTextField idetudiantCours = new JTextField();
        idetudiantCours.setFont(new Font("Arial", Font.BOLD, 14));
        idetudiantCours.setForeground(Color.black);
        idetudiantCours.setBounds(95, 130, 200, 30);
        idetudiantCours.setBorder(new RoundedBorder(5));
        idetudiantCours.setName(nom.getText());
        AjouteEtudiantCours.add(idetudiantCours);

        JLabel labelcours = new JLabel("Cours :");
        labelcours.setFont(new Font("Arial", Font.BOLD, 14));
        labelcours.setForeground(Color.white);
        labelcours.setBounds(95, 160, 150, 30);
        AjouteEtudiantCours.add(labelcours);

        JTextField nomcours = new JTextField();
        nomcours.setFont(new Font("Arial", Font.BOLD, 14));
        nomcours.setForeground(Color.black);
        nomcours.setName(postnom.getText());
        nomcours.setBounds(95, 190, 200, 30);
        nomcours.setBorder(new RoundedBorder(5));
        AjouteEtudiantCours.add(nomcours);

        JLabel codeCours = new JLabel("Code Cours :");
        codeCours.setFont(new Font("Arial", Font.BOLD, 14));
        codeCours.setForeground(Color.white);
        codeCours.setBounds(95, 220, 150, 30);
        AjouteEtudiantCours.add(codeCours);

        JTextField codeCoursChamps = new JTextField();
        codeCoursChamps.setFont(new Font("Arial", Font.BOLD, 14));
        codeCoursChamps.setForeground(Color.black);
        codeCoursChamps.setName(prenom.getText());
        codeCoursChamps.setBounds(95, 250, 200, 30);
        codeCoursChamps.setBorder(new RoundedBorder(5));
        AjouteEtudiantCours.add(codeCoursChamps);

        JLabel labelnote = new JLabel("Note :");
        labelnote.setFont(new Font("Arial", Font.BOLD, 14));
        labelnote.setForeground(Color.white);
        labelnote.setBounds(95, 280, 150, 30);
        AjouteEtudiantCours.add(labelnote);

        JTextField note = new JTextField();
        note.setFont(new Font("Arial", Font.BOLD, 14));
        note.setForeground(Color.black);
        note.setName(age.getText());
        note.setBounds(95, 310, 200, 30);
        note.setBorder(new RoundedBorder(5));
        AjouteEtudiantCours.add(note);

        //*********************************************************************************************************


        iconeajouteEtuCours.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                AjouteEtudiantCours.setVisible(true);
            }
        });
        contourCours.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                AjouteEtudiantCours.setVisible(false);
            }
        });
        String[] listeCours = {"ID Note", "ID Etudiant", "Nom Etudiant", "Postnom Etudiant", "Cours", "Code Cours", "Note"};
        DefaultTableModel modele = new DefaultTableModel(listeCours, 0);

        JTable tableau = new JTable(modele);

        JScrollPane scrollPaneCours = new JScrollPane(tableau);
        tableau.putClientProperty(1, "id_note");
        tableau.putClientProperty(2, "id_etudiant");
        tableau.putClientProperty(3, "nom");
        tableau.putClientProperty(4, "postnom");
        tableau.putClientProperty(5, "nomcours");
        tableau.putClientProperty(6, "codecours");
        tableau.putClientProperty(7, "note");
        scrollPaneCours.setBounds(120, 130, 900, 300); // Position et taille
        tableau.setBackground(new Color(5, 23, 66));
        tableau.setForeground(Color.lightGray);
        tableau.setSelectionBackground(new Color(61, 64, 152)); // fond de sélection
        tableau.setSelectionForeground(Color.WHITE); // texte sélectionné
        JTableHeader entete = tableau.getTableHeader();
        entete.setBackground(Color.BLACK);
        entete.setForeground(Color.WHITE);
        entete.setFont(new Font("Arial", Font.BOLD, 14));
        entete.setVisible(true);
        entete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        scrollPaneCours.add(tableau);
        contourCours.add(scrollPaneCours);

        boutonAjouterCours.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                DataBase.CreerCours();
                JOptionPane.showConfirmDialog(new JOptionPane(JOptionPane.INFORMATION_MESSAGE), "Voulez-vous Ajouter ce Cours...?");
                DataBase.AjouterCours(Integer.parseInt(idetudiantCours.getText()), nomcours.getText(), codeCoursChamps.getText(), Double.parseDouble(note.getText()));
                JOptionPane.showMessageDialog(new JOptionPane(JOptionPane.INFORMATION_MESSAGE), "Cours Ajouté Avec Succès...?");

                ResultSet rs = DataBase.AfficherCours();
                DefaultTableModel modele = (DefaultTableModel) tableau.getModel();
                tableau.setModel(modele);
                modele.setRowCount(0);
                try {

                    while (rs.next()) {
                        Object[] row = {
                                rs.getInt("id_note"),
                                rs.getInt("id_etudiant"),
                                rs.getString("nom"),
                                rs.getString("postnom"),
                                rs.getString("nomcours"),
                                rs.getString("codecours"),
                                rs.getDouble("note"),

                        };
                        modele.addRow(row);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

                super.mouseClicked(e);
                idetudiantCours.setText("");
                nomcours.setText("");
                codeCours.setText("");
                note.setText("");
                AjouteEtudiant.setVisible(false);
            }

        });
        iconeRestartPanelEtuCours.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                try (ResultSet rs = DataBase.AfficherCours();) {

                        DefaultTableModel modele = (DefaultTableModel)tableau.getModel();
                        modele.setRowCount(0);
                        tableau.setModel(modele);

                        while (rs.next()) {
                            Object[] row = {
                                    rs.getInt("id_note"),
                                    rs.getInt("id_etudiant"),
                                    rs.getString("nom"),
                                    rs.getString("postnom"),
                                    rs.getString("nomcours"),
                                    rs.getString("codecours"),
                                    rs.getDouble("note")
                            };
                            modele.addRow(row);
                        }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }


            }
        });
        afficherChar(debutAcceuiil);
    }
        public void afficherChar(PanelArrondi debutAcceuiil) {
             DefaultCategoryDataset  dataset= new DefaultCategoryDataset();
        try (Connection con = DataBase.connect();
             Statement stm = con.createStatement();
             ResultSet rs = stm.executeQuery("SELECT cours.nomcours, cours.note, etudiant.nom FROM cours,etudiant WHERE cours.id_etudiant = etudiant.id_etudiant");) {

            while (rs.next()) {
                String nomcourss = rs.getString("nomcours");
                double notes = rs.getDouble("note");
                String nom = rs.getString("nom");

                dataset.addValue(notes, "Note", nomcourss);
            }

            JFreeChart chart = ChartFactory.createBarChart("Notes Par cours", "cours", "Note", dataset);
            ChartPanel chartPanel = new ChartPanel(chart);
            debutAcceuiil.removeAll();
            debutAcceuiil.setLayout( new BorderLayout());
            debutAcceuiil.add(chartPanel,BorderLayout.CENTER);
            debutAcceuiil.validate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    }

