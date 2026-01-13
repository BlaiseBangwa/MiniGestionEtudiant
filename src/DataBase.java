import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.sql.*;
import java.sql.Statement;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.Executor;

import static java.sql.DriverManager.getConnection;

public class DataBase {
    public static Connection connect() {
        Connection con = null;
        try {
            String url = "jdbc:sqlite:gestionetudiant.db";
            con = getConnection(url);
            System.out.println("Connection established.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }

    public static void CreateEtudiant() {
        String sql = "CREATE TABLE IF NOT EXISTS etudiant (" + "id_etudiant INTEGER PRIMARY KEY AUTOINCREMENT," + "nom Text," + "postnom Text," + "prenom Text," + "age INTEGER)";

        try (Connection con = connect();
             Statement st = con.createStatement();) {
            st.executeUpdate(sql);
            System.out.println("Etudiant created.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void AjouterEtudiant(String nom, String postnom, String prenom, int age) {
        String sql = "INSERT INTO etudiant (nom,postnom,prenom,age) VALUES(?,?,?,?)";
        try (Connection con = connect();
             PreparedStatement prst = connect().prepareStatement(sql)) {
            prst.setString(1, nom);
            prst.setString(2, postnom);
            prst.setString(3, prenom);
            prst.setInt(4, age);
            prst.executeUpdate();
            System.out.println("etudiant insere avec success.");
        } catch (SQLException E) {
            throw new RuntimeException(E);
        }

    }

    public static ResultSet afficherEtudiant() {
        String sql = "SELECT * FROM etudiant";
        try {
            Connection con = connect();
            Statement stm = con.createStatement();
            return stm.executeQuery(sql);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public static void EffacerEtudiant(int id) {
        String url = "DELETE FROM etudiant WHERE id_etudiant = ?";
        try (Connection con = connect();
             PreparedStatement stm = connect().prepareStatement(url)) {

            stm.setInt(1, id);
            stm.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void modifierEtudiant(int id, String nom, String postnom, String prenom, int age) {
        String sql = "UPDATE etudiant SET nom=?,postnom=?,prenom=? WHERE id_etudiant = ?";
        try (Connection con = connect();
             PreparedStatement prs = connect().prepareStatement(sql);) {

            prs.setString(1, nom);
            prs.setString(2, postnom);
            prs.setString(3, prenom);
            prs.setInt(4, age);

            prs.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //******************************************************************************************************************************
    public static void CreerCours() {
        String sql = "CREATE TABLE IF NOT EXISTS cours (" + "id_note INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_etudiant INTEGER ," + "nomcours Text," + "codecours Text," + "note REAL," +
                "FOREIGN KEY(id_etudiant) references etudiant(id_etudiant))";

        try (Connection con = connect();
             Statement st = connect().createStatement();) {
            st.execute(sql);
            System.out.println("NOTE creer");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void AjouterCours(int id_etudiant, String nomcours, String codecours, Double note) {
        String url = "INSERT INTO cours(id_etudiant,nomcours,codecours,note) VALUES(?,?,?,?)";
        try (Connection con = connect();
             PreparedStatement prs = con.prepareStatement(url)) {
            prs.setInt(1, id_etudiant);
            prs.setString(2, nomcours);
            prs.setString(3, codecours);
            prs.setDouble(4, note);
            prs.executeUpdate();
            System.out.println("cours Cree avec succes");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public static ResultSet AfficherCours() {
        String url = "SELECT cours.id_note, cours.id_etudiant, etudiant.nom,etudiant.postnom, cours.nomcours, cours.codecours, cours.note FROM cours,etudiant WHERE cours.id_etudiant = etudiant.id_etudiant";
        try (Connection con = connect();
             Statement stm = con.createStatement();) {
            System.out.println("view in successfully");
            return stm.executeQuery(url);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public static ResultSet testAfficherCours() {
        String url = "SELECT cours.id_note, cours.id_etudiant, etudiant.nom,etudiant.postnom, cours.nomcours, cours.codecours, cours.note FROM cours,etudiant WHERE cours.id_etudiant = etudiant.id_etudiant";
        try (Connection con = connect();
             Statement stm = con.createStatement();
             ResultSet rs = stm.executeQuery(url)) {

            while (rs.next()) {
               System.out.println("Id_note"+rs.getInt("id_note")
                       + "\n id_etudiant :" + rs.getInt("id_etudiant")
                       +"\n nom :" +rs.getString("nom")
                       +"\n postnom :" +rs.getString("postnom")
                       +"\n nomcours :"+rs.getString("nomcours")
                       + "\n codecours :" + rs.getString("codecours")
                       + " \n note :"+rs.getDouble("note"));
            }
            return  stm.executeQuery(url);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }

}

