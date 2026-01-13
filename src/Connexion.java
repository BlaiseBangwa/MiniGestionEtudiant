import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class Connexion extends JFrame {
    public Connexion() {
        setTitle("Connexion ");
        setSize(500, 436);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setFocusableWindowState(true);
        setVisible(true);
        setBackground(new Color(10, 10, 20));
        setFont(new Font("Arial", Font.BOLD, 20));
        ImageIcon icon = new ImageIcon(Objects.requireNonNull(getClass().getResource("icones/Slack New.png")));
        setIconImage(icon.getImage());
        // panel principale


        JPanel paneauPrincipal = new JPanel();
        paneauPrincipal.setVisible(true);
        paneauPrincipal.setSize(500, 450);
        paneauPrincipal.setBackground(new Color(10, 10, 40));
        paneauPrincipal.setVisible(true);
        // paneauPrincipal.setBorder(createCompoundBorder(BorderFactory.createLineBorder(new Color(6, 67, 27)),BorderFactory.createEmptyBorder(15,15,15,15)));

        //Bordure contenant les formulaire

        PanelArrondi bordure = new PanelArrondi(50);
        bordure.setLayout(null);
        bordure.setBackground(new Color(10, 10, 20));
        bordure.setPreferredSize(new Dimension(470, 350));
        bordure.setVisible(true);
        //  bordure.setBorder(createCompoundBorder(BorderFactory.createLineBorder(new Color(6, 67, 27)),BorderFactory.createEmptyBorder(15,15,15,15)));

        //grand titre connexion
        JLabel titregrand = new JLabel("CONNEXION");
        titregrand.setFont(new Font("Arial", Font.BOLD, 25));
        titregrand.setBounds(0, 20, 10, 250);
        titregrand.setVisible(true);
        titregrand.setForeground(new Color(255, 255, 255));
        add(paneauPrincipal);

//les formulaire au milieu du panneau principal
        JLabel nomlabel = new JLabel("Pseudo :  \n");
        nomlabel.setForeground(Color.lightGray);
        nomlabel.setBounds(140, 40, 320, 30);
        nomlabel.setFont(new Font("Arial", Font.BOLD, 12));
        // placement.gridy++;
        bordure.add(nomlabel);


        JTextField nomchamps = new JTextField(15);
        // nomchamps.setSize(50,10);
        nomchamps.setBounds(140, 65, 200, 30);
        nomchamps.setBorder(new RoundedBorder(5));
        nomchamps.setFont(new Font("Arial", Font.BOLD, 12));
        nomchamps.setVisible(true);
        // placement.gridy++;
        bordure.add(nomchamps);


        // le champs pour le mot de passe
        JLabel nomPw = new JLabel("Mot de passe : \n");
        JPasswordField champPw = new JPasswordField(15);
        nomPw.setBounds(140, 100, 200, 30);
        champPw.setFont(new Font("Arial", Font.BOLD, 12));
        champPw.setBounds(140, 125, 200, 30);
        champPw.setBorder(new RoundedBorder(5));
        nomPw.setFont(new Font("Arial", Font.BOLD, 12));
        nomPw.setForeground(Color.lightGray);
        champPw.setVisible(true);

        bordure.add(nomPw);

        bordure.add(champPw);
        BoutonArrondi connexion = new BoutonArrondi("CONNEXION", 19);
        connexion.setBackground(new Color(5, 23, 66, 255));
        connexion.setForeground(Color.white);
        connexion.setFont(new Font("Arial", Font.BOLD, 13));
        connexion.setBounds(148, 165, 180, 35);
        connexion.setBorder(new RoundedBorder(5));


        bordure.add(connexion);
        // connexion.setBounds(10,250,250,500);
        JButton motdepasse = new JButton("Mot de passe oublié?");
        motdepasse.setBorderPainted(false);
        motdepasse.setBounds(138, 200, 200, 30);
        motdepasse.setContentAreaFilled(false);
        motdepasse.setCursor(new Cursor(Cursor.HAND_CURSOR));
        motdepasse.setForeground(Color.BLUE);

        bordure.add(motdepasse);
        JButton Comptecree = new JButton("Créer un Compte");
        Comptecree.setBorderPainted(false);
        Comptecree.setContentAreaFilled(false);
        Comptecree.setCursor(new Cursor(Cursor.HAND_CURSOR));
        Comptecree.setForeground(Color.BLUE);
        Comptecree.setBounds(143, 225, 200, 30);
        //Comptecree.setBounds(10,250,250,500);


        bordure.add(Comptecree);
        PanelArrondi icone = new PanelArrondi(70) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon photo = new ImageIcon("src\\icones\\Slack New.png");
                g.drawImage(photo.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        // icone.setSize(100,100);
        icone.setBackground(new Color(10, 10, 20));
        icone.setBounds(200, 255, 70, 70);
        icone.setVisible(true);

        bordure.add(icone);

        icone.setVisible(true);


        JLabel droit = new JLabel(" BlaiseBangwa ©2026 tout droits reservés");
        droit.setFont(new Font("Arial", Font.BOLD, 12));
        droit.setForeground(Color.LIGHT_GRAY);
        droit.setBounds(120, 320, 300, 30);


        bordure.add(droit);
        paneauPrincipal.add(titregrand);

        paneauPrincipal.add(bordure);

        setVisible(true);


        connexion.addActionListener(new ActionListener() {
            private Component Frame;

            @Override
            public void actionPerformed(ActionEvent e) {
                String nom = nomchamps.getText();
                String passw = champPw.getText();
                JOptionPane.showMessageDialog(new JOptionPane(), "Bonjour cher "+nomchamps.getText()+" Mot de Passe est Correct !");
                if (nom.equals("admin") || (passw.equals("1234"))) {
                    MainEtudiant main = new MainEtudiant();

                    main.setVisible(true);

                    dispose();


                } else {
                    JOptionPane.showMessageDialog(new JOptionPane(), "le Mot de Passe est inorrect !");
                }

            }
        });

    }

}

