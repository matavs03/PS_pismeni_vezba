/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import form.GlavnaForma;
import form.LoginForma;
import form.ModelTabelePoruke;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.Korisnik;
import model.Poruka;
import transfer.Receiver;
import transfer.Sender;
import transfer.ServerskiOdgovor;

/**
 *
 * @author lazar
 */
public class Komunikacija extends Thread{
    
    private static Komunikacija instance;
    public Sender sender;
    public Receiver receiver;
    private Socket s;
    private LoginForma lf;
    private GlavnaForma gf;
    private List<Korisnik> korisnici=new ArrayList<>();
    List<Poruka> poruke = new ArrayList<>();
    List<Poruka> poslednje3 = new ArrayList<>();
    List<Poruka> sveOsimPoslednje3 = new ArrayList<>();
    
    private Komunikacija(){
        try {
            s = new Socket("localhost", 9000);
            sender = new Sender(s);
            receiver = new Receiver(s);
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Poruka> getPoruke() {
        return poruke;
    }

    public List<Poruka> getPoslednje3() {
        return poslednje3;
    }
    
    

    @Override
    public void run() {
        while(true){
        ServerskiOdgovor so = (ServerskiOdgovor) receiver.receive();
        System.out.println("stigao odgovor "+ so.getOdgovor());
        
        if(so.getOdgovor() instanceof Poruka){
            Poruka p = (Poruka) so.getOdgovor();
            poruke.add(p);
            osveziTabelu();
            System.out.println(p.getTekst());
        }
        else if(so.getOdgovor() instanceof Korisnik){
            
            Korisnik k = (Korisnik) so.getOdgovor();
            if(k!=null){               
                    
                    gf = new GlavnaForma(k);
                    gf.setLocationRelativeTo(null);
                    gf.setVisible(true);
                    lf.dispose();
                    System.out.println(k);
                
                
                updateCbx();
                
                
            }
            else{
            JOptionPane.showMessageDialog(lf, "POGRESNI PARAMETRI");
            }
        } 
        else if(so.getOdgovor() instanceof List){
            korisnici = (List<Korisnik>) so.getOdgovor();
            updateCbx();
        }
        
        
        }
    }

    public void setLf(LoginForma lf) {
        this.lf = lf;
    }

    public void updateCbx(){
        gf.getCbxKorisnici().removeAllItems();
        if(korisnici!=null){
           for(Korisnik korisnik: korisnici){
                gf.getCbxKorisnici().addItem(korisnik);
        }
           gf.getCbxKorisnici().addItem(null);
           gf.getCbxKorisnici().setSelectedItem(null);
        }
        
    }
    
    public void osveziTabelu(){
        if(poruke.size()<3){
            poslednje3 = new ArrayList<>();
            for (int i = 0; i<poruke.size(); i++) {
                poslednje3.add(poruke.get(i));
            }
            ModelTabelePoruke mtb = new ModelTabelePoruke(poslednje3);
            gf.getTblPorukeNove().setModel(mtb);
        }
        else{
            poslednje3 = new ArrayList<>();
            for (int i = poruke.size()-3; i<poruke.size(); i++) {
                if(i<0) continue;
                poslednje3.add(poruke.get(i));
            }
            ModelTabelePoruke mtb = new ModelTabelePoruke(poslednje3);
            gf.getTblPorukeNove().setModel(mtb);
            sveOsimPoslednje3 = new ArrayList<>();
            for (int i = 0; i < poruke.size()-3; i++) {
                sveOsimPoslednje3.add(poruke.get(i));
            }
            ModelTabelePoruke mtb1 = new ModelTabelePoruke(sveOsimPoslednje3);
            gf.getTblPoruke().setModel(mtb1);
        }
        
    }
    
    public static Komunikacija getInstance(){
        if(instance==null)
            instance=new Komunikacija();
        return instance;
    }
}
