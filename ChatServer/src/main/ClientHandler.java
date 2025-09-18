/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.net.Socket;

/**
 *
 * @author lazar
 */
public class ClientHandler extends Thread{

    private Socket cs;

    public ClientHandler(Socket cs) {
        this.cs = cs;
    }
    
    
    
    @Override
    public void run() {
        //            BufferedReader in = new BufferedReader(new InputStreamReader(cs.getInputStream()));
//            String clientMessage = in.readLine();
//            System.out.println("Client says: "+clientMessage);
//            
//            BufferedReader inKey = new BufferedReader(new InputStreamReader(System.in));
//            String serverMessage = inKey.readLine();
//            
//            PrintWriter out = new PrintWriter(cs.getOutputStream(), true);
//            out.println(serverMessage);
                MessageReceiver mr = new MessageReceiver(cs);
                mr.start();
                MessageSender ms = new MessageSender(cs);
                ms.start();
    }
    
    
    
}
