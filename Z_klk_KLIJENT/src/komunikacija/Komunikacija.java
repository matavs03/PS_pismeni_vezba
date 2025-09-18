/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Korisnik;
import domen.Poruka;
import form.GlavnaForma;
import form.LoginForma;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import transfer.KZahtev;
import transfer.Operacije;
import transfer.Receiver;
import transfer.SOdgovor;
import transfer.Sender;

/**
 *
 * @author lazar
 */
public class Komunikacija extends Thread{
    private static Komunikacija instance;

    private Korisnik ulogovani;
    private Socket s;
    private Sender sender;
    private Receiver receiver;
    private LoginForma lf;
    private GlavnaForma gf;
    private List<Poruka> poruke = new ArrayList<>();
    private List<Poruka> poslednjeTriPoruke = new ArrayList<>();
    private List<Poruka> sveOsimPoslednjeTriPoruke = new ArrayList<>();
    
    private Komunikacija(){
        try {
            this.s = new Socket("localhost", 9000);
            this.sender = new Sender(s);
            this.receiver = new Receiver(s);
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static Komunikacija getInstance(){
        if(instance==null)
            instance=new Komunikacija();
        return instance;
    }

    public void setLf(LoginForma lf) {
        this.lf = lf;
    }

    public void setGf(GlavnaForma gf) {
        this.gf = gf;
    }

    public List<Poruka> getPoruke() {
        return poruke;
    }
    
    

    @Override
    public void run() {
        while(!s.isClosed() && s!=null){
            SOdgovor so = (SOdgovor) receiver.receive();
            System.out.println(so.getOdgovor());
            switch (so.getOperacija()) {
                case LOGIN:
                    if(so.getOdgovor()!=null){
                        ulogovani = (Korisnik) so.getOdgovor();
                        gf = new GlavnaForma();
                        gf.setLocationRelativeTo(null);
                        gf.setVisible(true);
                        lf.dispose();
                    }
                    else{
                        JOptionPane.showMessageDialog(null, "POGRESNI PARAMETRI");
                    }
                    break;
                    
                case VRATI_LISTU_POVEZANIH:
                    gf.popuniCbx((List<Korisnik>) so.getOdgovor());
                    break;
                
                case PORUKA:
                    Poruka p = (Poruka) so.getOdgovor();
                    poruke.add(p);
                    gf.osveziTabelu();
                    break;
                default:
                    throw new AssertionError();
            }
        }
    }

    public Korisnik getUlogovani() {
        return ulogovani;
    }
    
    

    public Receiver getReceiver() {
        return receiver;
    }

    public void login(Korisnik k) {
        KZahtev kz = new KZahtev(Operacije.LOGIN, k);
        sender.send(kz);
    }
    
    public void vratiListuPovezanih() {
        KZahtev kz = new KZahtev(Operacije.VRATI_LISTU_POVEZANIH, null);
        sender.send(kz);
    }

    public void posaljiPoruku(Poruka poruka) {
        KZahtev kz = new KZahtev(Operacije.PORUKA, poruka);
        sender.send(kz);
    }

    public List<Poruka> getPoslednjeTriPoruke() {
        return poslednjeTriPoruke;
    }

    public List<Poruka> getSveOsimPoslednjeTriPoruke() {
        return sveOsimPoslednjeTriPoruke;
    }
    
    
}
