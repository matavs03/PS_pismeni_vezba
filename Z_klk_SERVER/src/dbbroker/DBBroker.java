/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dbbroker;

import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import domen.Korisnik;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lazar
 */
public class DBBroker {

    public DBBroker() {
    }

    public List<Korisnik> ucitajKorisnike() {
        try {
            List<Korisnik> lista = new ArrayList<>();
            String upit = "SELECT * FROM users";
            
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                String username = rs.getString("username");
                String password = rs.getString("password");
                Korisnik k = new Korisnik(username, password);
                lista.add(k);
            }
            
            return lista;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void sacuvajKorisnika(Korisnik kor) {
        String upit  = "INSERT INTO users (username,password) VALUES(?,?)";
        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1, kor.getUsername());
            ps.setString(2, kor.getPassword());
            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
}
