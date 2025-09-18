/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;
import model.Operacija;

/**
 *
 * @author lazar
 */
public class KlijentskiZahtev implements Serializable {
    
    private Operacija operacija;
    private Object objekat;

    public KlijentskiZahtev() {
    }

    public KlijentskiZahtev(Operacija operacija, Object objekat) {
        this.operacija = operacija;
        this.objekat = objekat;
    }

    public Operacija getOperacija() {
        return operacija;
    }

    public void setOperacija(Operacija operacija) {
        this.operacija = operacija;
    }

    public Object getObjekat() {
        return objekat;
    }

    public void setObjekat(Object objekat) {
        this.objekat = objekat;
    }
    
    
    
}
