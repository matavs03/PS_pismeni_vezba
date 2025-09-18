/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class MessageReceiver extends Thread{
    
    Socket s;

    public MessageReceiver(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {
        try {
            while(true){
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                String message = in.readLine();
                System.out.println("Server says: "+message);
            }
        } catch (IOException ex) {
            Logger.getLogger(MessageReceiver.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
}
