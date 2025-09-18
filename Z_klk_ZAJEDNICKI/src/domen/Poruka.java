/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;

/**
 *
 * @author lazar
 */
public class Poruka implements Serializable{
    private Korisnik odKoga;
    private Korisnik kome;
    private String tekst;

    public Poruka() {
    }

    public Poruka(Korisnik odKoga, Korisnik kome, String tekst) {
        this.odKoga = odKoga;
        this.kome = kome;
        this.tekst = tekst;
    }

    public Korisnik getOdKoga() {
        return odKoga;
    }

    public void setOdKoga(Korisnik odKoga) {
        this.odKoga = odKoga;
    }

    public Korisnik getKome() {
        return kome;
    }

    public void setKome(Korisnik kome) {
        this.kome = kome;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }
    
    
}
