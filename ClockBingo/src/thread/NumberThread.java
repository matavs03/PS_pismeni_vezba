/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;


import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;

/**
 *
 * @author lazar
 */
public class NumberThread extends Thread{
    
    private final JLabel lblBroj;
    private boolean active;

    public NumberThread(JLabel lblBroj) {
        this.lblBroj = lblBroj;
        active=true;
    }
    

    @Override
    public void run() {
        while(active){
            lblBroj.setText((int)(Math.floor(Math.random()*10))+"");
            try {
                Thread.sleep(50);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public void stopThread(){
        this.active=false;
    }
    
    
}
