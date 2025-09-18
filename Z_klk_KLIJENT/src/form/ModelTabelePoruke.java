/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import domen.Poruka;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author lazar
 */
public class ModelTabelePoruke extends AbstractTableModel {

    List<Poruka> lista;
    String[] kolone = {"OD KOGA", "TEKST"};

    public ModelTabelePoruke(List<Poruka> lista) {
        this.lista = lista;
    }
    
    
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Poruka p = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.getOdKoga();
            case 1:
                if(p.getTekst().length()<20){
                    return p.getTekst();
                }
                return p.getTekst().substring(0, 20);
                
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
}
