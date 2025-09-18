/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author lazar
 */
public class Korisnik implements Serializable{
    private String korsnickoIme;

    public Korisnik() {
    }

    public Korisnik(String korsnickoIme) {
        this.korsnickoIme = korsnickoIme;
    }

    public String getKorsnickoIme() {
        return korsnickoIme;
    }

    public void setKorsnickoIme(String korsnickoIme) {
        this.korsnickoIme = korsnickoIme;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Korisnik other = (Korisnik) obj;
        return Objects.equals(this.korsnickoIme, other.korsnickoIme);
    }

    @Override
    public String toString() {
        return "Korisnik{" + "korsnickoIme=" + korsnickoIme + '}';
    }

    
    
    
}
