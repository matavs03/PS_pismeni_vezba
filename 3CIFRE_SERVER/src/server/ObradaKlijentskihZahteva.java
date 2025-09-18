/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import domen.Admin;
import domen.Cifra;
import domen.Operacija;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.KZahtev;
import komunikacija.Receiver;
import komunikacija.SOdgovor;
import komunikacija.Sender;

/**
 *
 * @author lazar
 */
public class ObradaKlijentskihZahteva extends Thread{
    private Socket s;
    private boolean kraj=false;
    Sender sender;
    Receiver receiver;
    
    
    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        sender = new Sender(s);
        receiver = new Receiver(s);
    }

    @Override
    public void run() {
        while(s!=null && !s.isClosed()){
            KZahtev kz = (KZahtev) receiver.receive();
            SOdgovor so = new SOdgovor();
            switch (kz.getOperacija()) {
                case Operacija.POGODI_CIFRU:
                    Cifra cifra = (Cifra) kz.getParametar();
                    Cifra cifraZaVracanje = Controller.getInstance().pogodi(cifra);
                    so.setOdgovor(cifraZaVracanje);
                    break;
                default:
                    throw new AssertionError();
            }
            sender.send(so);
            if(Controller.getInstance().getBrojPogodjenih()==3){
                Controller.getInstance().krajIgre("Klijent je pobedio");
                return;
            }
            if(Controller.getInstance().getBrojPokusaja()==5){
                Controller.getInstance().krajIgre("Klijent je izgubio");
                return;
            }
        }
    }

    void zaustaviNit() {
        if(s!=null && !s.isClosed()){
            try {
                s.close();
                interrupt();
            } catch (IOException ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    
}
