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
public class Server extends Thread{
    private ServerSocket ss;
    private boolean kraj = false;
    
    @Override
    public void run() {
        
        try {
            ss = new ServerSocket(9000);
            System.out.println("Serverski soket otvoren");
            
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        while(!kraj){
            try {
                Socket s = ss.accept();
                System.out.println("Klijent povezan");
                ObradaKlijentskihZahteva klijent = new ObradaKlijentskihZahteva(s);
                Controller.getInstance().getNiti().add(klijent);
                klijent.start();
            } catch (IOException ex) {
                
            }
        }
        
    }
    
    public void zaustaviServer(){
        kraj=true;
        Controller.getInstance().sacuvajNoveKorisnikeUBazi();
        for (ObradaKlijentskihZahteva klijent : Controller.getInstance().getNiti()) {
            klijent.zaustaviNit();
        }
        try {
            if(!ss.isClosed() && ss!=null){
                ss.close();
                System.out.println("Serverski soket zatvoren");
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
}
