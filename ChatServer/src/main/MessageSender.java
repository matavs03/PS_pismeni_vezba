/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class MessageSender extends Thread{
    
    Socket s;

    public MessageSender(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {
        try {
            while(true){
                BufferedReader inK = new BufferedReader(new InputStreamReader(System.in));
                String message = inK.readLine();

                PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                out.println(message);
           
            }
        } catch (IOException ex) {
            Logger.getLogger(MessageSender.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
}
