/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.io.IOException;
import java.net.ServerSocket;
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
            ServerSocket ss = new ServerSocket(9000);
            System.out.println("Waiting for client...");
            while(true){
                Socket cs = ss.accept();
                ClientHandler ch = new ClientHandler(cs);
                System.out.println("Client connected!");
                ch.start();           
            }
        } catch (IOException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
