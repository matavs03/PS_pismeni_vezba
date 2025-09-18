/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;

/**
 *
 * @author lazar
 */
public class ClockThread implements Runnable{

    private final JLabel lblClock;

    public ClockThread(JLabel lblClock) {
        this.lblClock = lblClock;
    }
    
    
    
    @Override
    public void run() {
        DateFormat df = new SimpleDateFormat("dd.MM.yyyy. <-> HH:mm:ss");
        while(true){
            lblClock.setText("Time: "+df.format(new Date()));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(ClockThread.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
