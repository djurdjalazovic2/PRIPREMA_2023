/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Nastavnik;

/**
 *
 * @author admin
 */
public class ModelTabeleNastavnici extends AbstractTableModel {
    
    private final String[] kolone = {"IME", "PREZIME", "ZVANJE"};
    private List<Nastavnik> nastavnici = new ArrayList<>();
    
     public ModelTabeleNastavnici(List<Nastavnik> nastavnici){
        this.nastavnici = nastavnici;
    }

    public List<Nastavnik> getNastavnici() {
        return nastavnici;
    }

     
    @Override
    public int getRowCount() {
        return nastavnici.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
        
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Nastavnik n = nastavnici.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> n.getIme();
            case 1 -> n.getPrezime();
            case 2 -> n.getZvanje().getNaziv();
            default -> "N/A";
        };
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
}
