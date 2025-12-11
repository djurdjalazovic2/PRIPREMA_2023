/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.util.List;
import model.Zvanje;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Nastavnik;
/**
 *
 * @author admin
 */
public class DBBroker {

    public List<Zvanje> popuniComboBox() {
        String upit = "SELECT* FROM ZVANJE";
        List<Zvanje> zvanja = new ArrayList<>();
        try {
            Statement ps = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = ps.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("id");
                String naziv = rs.getString("naziv");
                Zvanje z = new Zvanje(id, naziv);
                zvanja.add(z);
            } 
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return zvanja;
    }

    public boolean unesiNastavnika(Nastavnik n) {
        String upit = "INSERT INTO NASTAVNIK(IME,PREZIME,ID_ZVANJE) VALUES (?,?,?)";
        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1,n.getIme());
            ps.setString(2, n.getPrezime());
            ps.setInt(3, n.getZvanje().getId());
            int rez = ps.executeUpdate();
            if(rez==0)
                return false;
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public List<Nastavnik> ucitajNastavnike() {
        List<Nastavnik> nastavnici = new ArrayList<>();
        List<Zvanje> zvanja = new ArrayList<>();
        String upit = "Select* from nastavnik";
        
        
        try {
                String upitPomocni = "select* from zvanje";
                Statement st1 = Konekcija.getInstance().getConnection().createStatement();
                ResultSet rs1 =st1.executeQuery(upitPomocni);
                while(rs1.next()){
                    int zvanje_id = rs1.getInt("id");
                    String naziv = rs1.getString("naziv");
                    Zvanje z = new Zvanje(zvanje_id, naziv);
                    zvanja.add(z);
                }
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("id");
                String ime = rs.getString("ime");
                String prezime = rs.getString("Prezime");
                int idz = rs.getInt("id_zvanje");
                Nastavnik n;
                for (Zvanje zvanje : zvanja) {
                    if(zvanje.getId()==idz){
                        n = new Nastavnik(id, ime, prezime, zvanje);
                        nastavnici.add(n);
                    }

                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return nastavnici;
    }

    public boolean obrisiNastavnika() {
        Nastavnik n = controller.Controller.getOdabraniNastavnik();
        String upit = "DELETE FROM NASTAVNIK WHERE ID="+n.getId();
        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            int rez = ps.executeUpdate();
            if(rez==0)
                return false;
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public boolean izmeniNastavnika(Nastavnik novi, Nastavnik stari) {
            String upit = "UPDATE NASTAVNIK SET IME = ?, PREZIME=?, ID_ZVANJE=? WHERE ID="+stari.getId();
        try {
            PreparedStatement ps  = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1, novi.getIme());
            ps.setString(2, novi.getPrezime());
            ps.setInt(3, novi.getZvanje().getId());
            int rez = ps.executeUpdate();
            if(rez == 0)
                return false;
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
            
    }
    
}
