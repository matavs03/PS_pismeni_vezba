/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Poruka;

/**
 *
 * @author lazar
 */
public class ModelTabelePoruke extends AbstractTableModel {

    List<Poruka> poruke;
    String[] kolone = {"Poruka", "Vreme", "Posiljalac", "Primalac"};

    public ModelTabelePoruke(List<Poruka> poruke) {
        this.poruke = poruke;
    }

    @Override
    public int getRowCount() {
        return poruke.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Poruka p = poruke.get(rowIndex);
        switch (columnIndex) {
            case 0:
                String vreme = p.getDatumVreme().getHour()+ ":"+p.getDatumVreme().getMinute()+":"+p.getDatumVreme().getSecond();
                return vreme;
                
            case 1:
                if(p.getTekst().length()>20)
                    return p.getTekst().substring(0,20);
                return p.getTekst();
                
            case 2:
                return p.getAutor().toString();
               
            case 3:
                if(p.getNamenjena()!=null)
                    return p.getNamenjena().toString();
                return "Svima";
                
            default:
                throw new AssertionError();
        }
        
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    

}
