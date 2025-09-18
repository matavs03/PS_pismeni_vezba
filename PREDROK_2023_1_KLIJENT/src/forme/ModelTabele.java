/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.MatOp;

/**
 *
 * @author lazar
 */
public class ModelTabele extends AbstractTableModel {

    private List<MatOp> lista;
    private String[] kolone = {"operand1","operacija","operand2","rezultat"};

    public ModelTabele(List<MatOp> lista) {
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
        MatOp op = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return op.getOperand1();
            case 1:
                return op.getOperacija();
            case 2:
                return op.getOperand2();
            case 3:
                return op.getRez();
                
            default:
                throw new AssertionError();
        }
        
    }
    
}
