/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Cifra;
import domen.Operacija;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class Komunikacija {
    private static Komunikacija instance;
    private Socket s;
    private Sender sender;
    private Receiver receiver;
    
    private Komunikacija(){
        try {
            this.s = new Socket("localhost", 9000);
            sender = new Sender(s);
            receiver = new Receiver(s);
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Socket getS() {
        return s;
    }
    
    
    
    public static Komunikacija getInstance(){
        if(instance==null)
            instance=new Komunikacija();
        return instance;
    }

    public Cifra pogodiBroj(Cifra cifra) {
        KZahtev z = new KZahtev(Operacija.POGODI_CIFRU, cifra);
        sender.send(z);
        SOdgovor odgovor = (SOdgovor) receiver.receive();
        return (Cifra)odgovor.getOdgovor();
    }
}
