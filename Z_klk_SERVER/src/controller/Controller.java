/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dbbroker.DBBroker;
import domen.Admin;
import domen.Korisnik;
import form.ServerskaForma;
import java.util.ArrayList;
import java.util.List;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author lazar
 */
public class Controller {
    private static Controller instance;
    private List<Admin> admini = new ArrayList<>();
    private Admin ulogovani;
    private List<ObradaKlijentskihZahteva> niti = new ArrayList<>();
    private List<Korisnik> sviKorisnici = new ArrayList<>();
    private DBBroker dbb;
    private List<Korisnik> noviKorisnici = new ArrayList<>();
    private List<Korisnik> povezaniKorisnici = new ArrayList<>();
    private ServerskaForma sf;
    
    private Controller(){
        admini.add(new Admin("pera@gmail.com", "123456", "Pera", "Peric"));
        admini.add(new Admin("maragmail.com", "654321", "Mara", "Maric"));
        dbb = new DBBroker();
        ucitajKorisnikeIzTabele();
    }
    
    public static Controller getInstance(){
        if(instance==null)
            instance=new Controller();
        return instance;
    }

    public Admin adminLogin(Admin a) {
        for (Admin admin : admini) {
            if(admin.equals(a)){
                ulogovani = admin;
                return admin;
            }
        }
        return null;
    }

    public Admin getUlogovani() {
        return ulogovani;
    }

    public List<ObradaKlijentskihZahteva> getNiti() {
        return niti;
    }

    public void ucitajKorisnikeIzTabele() {
        sviKorisnici = dbb.ucitajKorisnike();
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }

    public ServerskaForma getSf() {
        return sf;
    }
    
    

    public List<Korisnik> getSviKorisnici() {
        return sviKorisnici;
    }

    public List<Korisnik> getNoviKorisnici() {
        return noviKorisnici;
    }

    public void sacuvajNoveKorisnikeUBazi() {       
        if(noviKorisnici.size()!=0){
            for (Korisnik kor : noviKorisnici) {
                dbb.sacuvajKorisnika(kor);
            }
        }
        else{
            return;
        }
    }

    public Korisnik korisnikLogin(Korisnik korisnik) {
        for (Korisnik k : sviKorisnici) {
            if(k.equals(korisnik)){
                return k;
            }
        }
        return null;
    }

    public List<Korisnik> getPovezaniKorisnici() {
        return povezaniKorisnici;
    }
    
    
    
    
}
