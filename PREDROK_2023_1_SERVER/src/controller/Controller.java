/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author lazar
 */
public class Controller {
    private static Controller instance;
    private List<ObradaKlijentskihZahteva> klijenti = new ArrayList<>();
    private int maxBrojKorisnika=0;
    private List<String> korisnickaImena = new ArrayList<>();
    
    private Controller(){
        
    }
    
    public static Controller getInstance(){
        if(instance==null)
            instance=new Controller();
        return instance;
    }

    public List<ObradaKlijentskihZahteva> getKlijenti() {
        return klijenti;
    }

    public int getMaxBrojKorisnika() {
        return maxBrojKorisnika;
    }

    public void setMaxBrojKorisnika(int maxBrojKorisnika) {
        this.maxBrojKorisnika = maxBrojKorisnika;
    }

    public List<String> getKorisnickaImena() {
        return korisnickaImena;
    }
    
    
    
    
}
