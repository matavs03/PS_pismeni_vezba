/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.Korisnik;
import operacija.Operacija;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author lazar
 */
public class ObradaKlijentskihZahteva extends Thread{
    private Socket s;
    private String korIme;
    
    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {
        while(true){
            KlijentskiZahtev kz = primi();
            if (kz == null) {
            // Klijent je prekinuo vezu – zatvaramo ovu nit
            System.out.println("Klijent se diskonektovao.");
            Controller.getInstance().getKlijenti().remove(this);
            break; // izađi iz while petlje da nit završi
        }
            ServerskiOdgovor so = new ServerskiOdgovor();
            switch (kz.getOperacija()) {
                case Operacija.LOGIN:
                    Korisnik k = (Korisnik) kz.getZahtev();
                    if(controller.Controller.getInstance().getKorisnickaImena().contains(k.getKorsnickoIme())){
                        so.setOdgovor(null);
                        Controller.getInstance().getKlijenti().remove(this);
                        
                    }
                    else{
                        controller.Controller.getInstance().getKorisnickaImena().add(k.getKorsnickoIme());
                        this.korIme=k.getKorsnickoIme();
                        so.setOdgovor(k);
                    }
                    break;
                    
                case Operacija.RACUNAJ:
                    
                    String izraz = (String) kz.getZahtev();
                    String[] polja = izraz.split(";");
                    int operand1 = Integer.parseInt(polja[0]);
                    int operand2 = Integer.parseInt(polja[1]);
                    String operacija = polja[2];
                    if(!operacija.equals("+") && !operacija.equals("-") && !operacija.equals("*") && !operacija.equals("/") && !operacija.equals("stepen") && 
                            !operacija.equals("koren")){
                        System.out.println("Operacija nije dobra");
                        return;
                        }
                    double rez=0;
                    switch (operacija) {
                        case "+":
                            rez = operand1+operand2;
                            
                            break;
                        case "-":
                             rez = operand1-operand2;
                            
                            break;
                        case "*":
                            rez = operand1*operand2;
                            
                            break;
                        case "/":
                            rez = operand1/operand2;
                            
                            break;
                        case "stepen":
                            rez = (int) Math.pow(operand1, operand2);
                            
                            break;
                        case "koren":
                            double opr2=1.0/(double)operand2;
                            System.out.println(opr2);
                            rez = (int) Math.pow(operand1, opr2);
                            
                            break;
                        default:
                            throw new AssertionError();
                    }
                    so.setOdgovor(rez);
                    
                    break;
                case Operacija.ODJAVA:
                    Korisnik kZaOdjavu = (Korisnik) kz.getZahtev();
                    String ime = kZaOdjavu.getKorsnickoIme();
                    for(ObradaKlijentskihZahteva klijent: Controller.getInstance().getKlijenti()){
                        if(klijent.korIme.equals(ime)){
                            Controller.getInstance().getKlijenti().remove(klijent);
                            break;
                            
                        }
                }
                    Controller.getInstance().getKorisnickaImena().remove(ime);
                    System.out.println("Broj niti: "+Controller.getInstance().getKlijenti().size());
                    
                    
                    break;
                default:
                    throw new AssertionError();
            }
            posalji(so);
            System.out.println("Broj niti: "+Controller.getInstance().getKlijenti().size());
        }
    }
    
    private KlijentskiZahtev primi(){
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return (KlijentskiZahtev) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    private void posalji(ServerskiOdgovor so){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void prekiniKonekciju() {
        try {
        if (korIme != null) {
            Controller.getInstance().getKorisnickaImena().remove(korIme);
        }
        Controller.getInstance().getKlijenti().remove(this);
        if (s != null && !s.isClosed()) s.close();
    } catch (IOException ex) {
        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
    }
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
        final ObradaKlijentskihZahteva other = (ObradaKlijentskihZahteva) obj;
        return Objects.equals(this.korIme, other.korIme);
    }
    
    
    
}
