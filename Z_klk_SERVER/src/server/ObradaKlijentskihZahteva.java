/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import domen.Korisnik;
import domen.Poruka;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import transfer.KZahtev;
import transfer.Operacije;
import transfer.Receiver;
import transfer.SOdgovor;
import transfer.Sender;

/**
 *
 * @author lazar
 */
public class ObradaKlijentskihZahteva extends Thread {

    private Socket s;
    private Korisnik korisnik;
    private Sender sender;
    private Receiver receiver;
    

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        this.sender = new Sender(s);
        this.receiver = new Receiver(s);
    }

    @Override
    public void run() {
        while (!s.isClosed() && s != null) {
            KZahtev kz = (KZahtev) receiver.receive();
            System.out.println(kz.getOperacija()+"   "+kz.getParametar());
            switch (kz.getOperacija()) {
                case LOGIN:
                    Korisnik k = Controller.getInstance().korisnikLogin((Korisnik) kz.getParametar());
                    SOdgovor so = new SOdgovor(Operacije.LOGIN, k);
                    posaljiKorisniku(so);
                    
                    if (k != null) {
                        korisnik = k;
                        Controller.getInstance().getPovezaniKorisnici().add(k);
                        for (Korisnik kor : Controller.getInstance().getSviKorisnici()) {
                            if (kor.getUsername().equals(k.getUsername())) {
                                kor.setPovezan(true);
                                break;
                            }
                        }
                        posaljiListu();
                        Controller.getInstance().getSf().osveziTabelu();
                    }
//                    posaljiKorisniku(so);
                    break;
                case VRATI_LISTU_POVEZANIH:
                    posaljiListu();
                    break;
                    
                case PORUKA:
                    Poruka p = (Poruka) kz.getParametar();
                    so = new SOdgovor(Operacije.PORUKA, p);
                    if(p.getKome()==null){
                        for (ObradaKlijentskihZahteva okz : Controller.getInstance().getNiti()) {
                            okz.posaljiKorisniku(so);
                        }
                    }
                    else{
                        for (ObradaKlijentskihZahteva okz : Controller.getInstance().getNiti()) {
                            if(okz.getKorisnik().equals(p.getKome())){
                                okz.posaljiKorisniku(so);
                            }
                        }
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        }
    }

    void zaustaviNit() {
        try {
            s.close();
            interrupt();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void posaljiKorisniku(SOdgovor so) {
        sender.send(so);
    }

    public void posaljiListu() {
        SOdgovor so = new SOdgovor(Operacije.VRATI_LISTU_POVEZANIH, Controller.getInstance().getPovezaniKorisnici());
        System.out.println(so.getOdgovor());
        for (ObradaKlijentskihZahteva okz : Controller.getInstance().getNiti()) {
            okz.posaljiKorisniku(so);
        }
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }
    
    

}
