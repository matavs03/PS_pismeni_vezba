/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class PokreniServer extends Thread{
    private ServerSocket ss;
    private boolean kraj=false;

 
    @Override
    public void run() {
        try {
            ss = new ServerSocket(9000);
            System.out.println("Soket otvoren, cekam klijente...");
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
        while(!kraj){
            try {
                
                
                Socket s = ss.accept();
                if(Controller.getInstance().getKlijenti().size()<Controller.getInstance().getMaxBrojKorisnika()){
                   
                   ObradaKlijentskihZahteva klijent = new ObradaKlijentskihZahteva(s);
                   Controller.getInstance().getKlijenti().add(klijent);
                    System.out.println("Klijent #"+Controller.getInstance().getKlijenti().size()+" povezan!");
                   klijent.start();
                    System.out.println("Broj niti: "+Controller.getInstance().getKlijenti().size());
                }
                else{
                    System.out.println("Dostignut je max broj korisnika!");
                    System.out.println("Broj niti: "+Controller.getInstance().getKlijenti().size());
                    s.close();
                    
                }
                
            } catch (IOException ex) {
                Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    public void zaustaviServer(){
        kraj=true;
    }
    
    
}
