/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class Main {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 9000);
           
                MessageReceiver mr = new MessageReceiver(s);
                mr.start();

                MessageSender ms = new MessageSender(s);
                ms.start();
           
        } catch (IOException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
