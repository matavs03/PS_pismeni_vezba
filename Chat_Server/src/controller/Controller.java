/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import form.ModelTabelePoruke;
import form.ServerskaForma;
import java.util.ArrayList;
import java.util.List;
import model.Korisnik;
import model.Poruka;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author lazar
 */
public class Controller {
    private static Controller instance;
    List<Korisnik> korisnici = new ArrayList<>();
    List<Korisnik> logovaniKorisnici = new ArrayList<>();
    List<Poruka> poruke = new ArrayList<>();
    ServerskaForma sf;
    List<ObradaKlijentskihZahteva> klijenti = new ArrayList();
    
    public List<ObradaKlijentskihZahteva> getKlijenti() {
        return klijenti;
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public List<Korisnik> getLogovaniKorisnici() {
        return logovaniKorisnici;
    }
    
    
    
    public List<Poruka> getPoruke() {
        return poruke;
    }

    
    
    
    private Controller(){
        
        korisnici.add(new Korisnik("pera1@gmail.com", "k1", "Pera 1", "Peric 1"));
        korisnici.add(new Korisnik("pera2@gmail.com", "k2", "Pera 2", "Peric 2"));
        korisnici.add(new Korisnik("pera3@gmail.com", "k3", "Pera 3", "Peric 3"));
    }
    
    public static Controller getInstance(){
        if(instance==null)
            instance=new Controller();
        return instance;
    }
    
    public void osveziTabelu(){
        ModelTabelePoruke mtb = new ModelTabelePoruke(poruke);
        sf.getTblPoruke().setModel(mtb);
    }

    public Korisnik login(Korisnik k) {
        for(Korisnik korisnik: korisnici){
            if(k.equals(korisnik)){
                korisnici.remove(korisnik);
                return korisnik;
            }
        }
        return null;
    }

    

    
}
