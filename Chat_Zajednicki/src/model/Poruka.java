/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalTime;

/**
 *
 * @author lazar
 */
public class Poruka implements Serializable{
    private LocalTime datumVreme;
    private String tekst;
    private Korisnik autor;
    private Korisnik namenjena;

    public Poruka() {
    }

    public Poruka(LocalTime datumVreme, String tekst, Korisnik autor, Korisnik namenjena) {
        this.datumVreme = datumVreme;
        this.tekst = tekst;
        this.autor = autor;
        this.namenjena = namenjena;
    }

    public LocalTime getDatumVreme() {
        return datumVreme;
    }

    public void setDatumVreme(LocalTime datumVreme) {
        this.datumVreme = datumVreme;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    public Korisnik getAutor() {
        return autor;
    }

    public void setAutor(Korisnik autor) {
        this.autor = autor;
    }

    public Korisnik getNamenjena() {
        return namenjena;
    }

    public void setNamenjena(Korisnik namenjena) {
        this.namenjena = namenjena;
    }

    
}
