/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class Server extends Thread{
    private ServerSocket ss;
    private boolean kraj=false;
    ObradaKlijentskihZahteva klijent;

    @Override
    public void run() {
        try {
            ss = new ServerSocket(9000);
            System.out.println("SS OTVOREN");
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
        while(!kraj){
            try {
                Socket s = ss.accept();
                System.out.println("KLIJENT POVEZAN");
                klijent = new ObradaKlijentskihZahteva(s);
                klijent.start();
            }catch(SocketException socketex){
                
                System.out.println("Klijent se odvezao");
                zaustaviServer();
            }
            catch (IOException ex) {
                Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
    
    public void zaustaviServer(){
        kraj=true;
        if(ss!=null && !ss.isClosed()){
            try {
                klijent.zaustaviNit();
                ss.close();
            } catch (IOException ex) {
                Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    
}
