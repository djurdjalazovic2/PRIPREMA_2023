/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import java.util.List;
import model.Nastavnik;
import model.Zvanje;

/**
 *
 * @author admin
 */
public class Controller {
    
    private static Controller instance;
    private DBBroker dbb;
    
    private static Nastavnik odabraniNastavnik = null;
    
    private Controller(){
        dbb = new DBBroker();
    }
    
    public static Controller getInstance(){
        if(instance ==null)
            instance = new Controller();
        return instance;
    }

    public static Nastavnik getOdabraniNastavnik() {
        return odabraniNastavnik;
    }

    public static void setOdabraniNastavnik(Nastavnik odabraniNastavnik) {
        Controller.odabraniNastavnik = odabraniNastavnik;
    }

    
    
    public List<Zvanje> popuniComboBox() {
        return dbb.popuniComboBox();
    }

    public boolean unesiNastavnika(Nastavnik n) {
        return dbb.unesiNastavnika(n);
    }

    public List<Nastavnik> ucitajNastavnike() {
        return dbb.ucitajNastavnike();
    }

    public boolean obrisiNastavnika() {
        return dbb.obrisiNastavnika();
    }

    public boolean izmeniNastavnika(Nastavnik novi, Nastavnik stari) {
        return dbb.izmeniNastavnika(novi,stari);
    }
 
    
    
}
