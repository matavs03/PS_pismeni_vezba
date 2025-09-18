/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;

/**
 *
 * @author lazar
 */
public class SOdgovor implements Serializable{
    private Operacije operacija;
    private Object odgovor;

    public SOdgovor() {
    }

    public SOdgovor(Operacije operacija, Object odgovor) {
        this.operacija = operacija;
        this.odgovor = odgovor;
    }

    public Operacije getOperacija() {
        return operacija;
    }

    public void setOperacija(Operacije operacija) {
        this.operacija = operacija;
    }

    public Object getOdgovor() {
        return odgovor;
    }

    public void setOdgovor(Object odgovor) {
        this.odgovor = odgovor;
    }
    
    
}
