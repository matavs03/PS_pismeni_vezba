/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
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
            System.out.println("Pokrenut server...");
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
        while(!kraj){
            try {
                Socket s = ss.accept();
                System.out.println("Klijent povezan");
                ObradaKlijentskihZahteva nit = new ObradaKlijentskihZahteva(s);
                Controller.getInstance().getKlijenti().add(nit);
                nit.start();
            } catch(SocketException ex){
                System.out.println("Soket zatvoren!");
            } catch (IOException ex) {
                Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void zaustaviServer(){
        kraj=true;
        try {
            for(ObradaKlijentskihZahteva k: Controller.getInstance().getKlijenti()){
                k.prekiniNit();
            }
            ss.close();
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
}
