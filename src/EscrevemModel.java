/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class EscrevemModel {
    
    static void create(EscrevemBean es,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Escrevem (codLivro,CodAutor) VALUES(?,?)");
        st.setInt(1, es.getCodLivro());
        st.setInt(2,es.getCodAutor());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT Codlivro, CodAutor FROM Escrevem";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new EscrevemBean(result.getInt(1),result.getInt(2)));
            }
        return list;
    } 
    
}
