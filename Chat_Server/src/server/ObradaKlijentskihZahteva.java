/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Korisnik;
import model.Poruka;
import transfer.KlijentskiZahtev;
import transfer.Receiver;
import transfer.Sender;
import transfer.ServerskiOdgovor;

/**
 *
 * @author lazar
 */
public class ObradaKlijentskihZahteva extends Thread{
    private Socket s;
    private boolean kraj=false;
    Receiver receiver;
    Sender sender;
    private Korisnik korisnik;
    
    
    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }
    
    

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        receiver = new Receiver(s);
        sender = new Sender(s);
    }

    @Override
    public void run() {
        while(!kraj){
            KlijentskiZahtev kz = (KlijentskiZahtev) receiver.receive();
            
            switch (kz.getOperacija()) {
                case LOGIN:
                    Korisnik k = (Korisnik) kz.getObjekat();
                    Korisnik korisnik1 = Controller.getInstance().login(k);
                    if(korisnik1!=null){
                        this.korisnik=korisnik1;
                        Controller.getInstance().getLogovaniKorisnici().add(korisnik);
                        
                    }
                    if(korisnik1==null){
                        this.korisnik=korisnik1;
                        posaljiLoginInfo(korisnik);
                        continue;
                    }
                    posaljiLoginInfo(korisnik);
                    for(ObradaKlijentskihZahteva kl: Controller.getInstance().getKlijenti()){  
                            kl.posaljiListuKorisnika(Controller.getInstance().getLogovaniKorisnici());                           
                        }
                    break;
                    
                case POSALJI_PORUKU:
                    Poruka poruka = (Poruka) kz.getObjekat();
                    Controller.getInstance().getPoruke().add(poruka);
                    Controller.getInstance().osveziTabelu();
                    System.out.println(poruka.getTekst());
                    if(poruka.getNamenjena()==null){
                        for(ObradaKlijentskihZahteva kl: Controller.getInstance().getKlijenti()){
                            System.out.println(poruka.getTekst());
                            System.out.println(kl.getKorisnik());
                            kl.posaljiPorukuKlijentu(poruka);
                        }
                    }
                    else{
                        for(ObradaKlijentskihZahteva kl: Controller.getInstance().getKlijenti()){
                            if(kl.getKorisnik().equals(poruka.getNamenjena())){
                                kl.posaljiPorukuKlijentu(poruka);
                            }
                            
                        }
                    }
                    break;
                default:
                    throw new AssertionError();
            }
           
        }
    }

    public void prekiniNit() {
        kraj=true;
        try {
            s.close();
            interrupt();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void posaljiPorukuKlijentu(Poruka poruka) {
        ServerskiOdgovor so = new ServerskiOdgovor();
        so.setOdgovor(poruka);
        sender.send(so);
    }

    private void posaljiLoginInfo(Korisnik korisnik) {
        ServerskiOdgovor so = new ServerskiOdgovor();
        so.setOdgovor(korisnik);
        sender.send(so);
    }

    private void posaljiListuKorisnika(List<Korisnik> korisnici) {
        ServerskiOdgovor so = new ServerskiOdgovor();
        so.setOdgovor(korisnici);
        sender.send(so);
    }

    
   
    
    
}
