/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Admin;
import domen.Cifra;
import forme.ServerskaForma;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author lazar
 */
public class Controller {
    private static Controller instance;
    List<Admin> admini = new ArrayList<>();
    List<Cifra> cifre = new ArrayList<>();
    int brojPokusaja = 0;
    int brojPogodjenih = 0;
    private ServerskaForma sf;
    
    private Controller(){
        admini.add(new Admin("pera@gmail.com", "123456", "Pera", "Peric"));
        admini.add(new Admin("mara@gmail.com", "654321", "Mara", "Maric"));
    }

    public List<Cifra> getCifre() {
        return cifre;
    }

    public int getBrojPokusaja() {
        return brojPokusaja;
    }

    public int getBrojPogodjenih() {
        return brojPogodjenih;
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }
    
    
    
    
    public static Controller getInstance(){
        if(instance==null)
            instance = new Controller();
        return instance;
    }

    public Admin login(Admin a) {
        for(Admin admin: admini){
            if(a.equals(admin)){
                return admin;
            }
        }
        return null;
    }

    public void dodajCifru(Cifra cifra) {
        
        cifre.add(cifra);
    }

    public Cifra pogodi(Cifra cifra) {
        brojPokusaja++;
        for(Cifra c: cifre){
            if(c.equals(cifra)){
                brojPogodjenih++;
                
                return c;
            }
        }
        
        return cifra;
    }

    public void krajIgre(String poruka) {
        cifre.removeAll(cifre);
        brojPogodjenih=0;
        brojPokusaja=0;
        sf.getBtnZapocni().setEnabled(false);
        sf.resetujTabelu();
        sf.tabelaMetoda();
    }
}
