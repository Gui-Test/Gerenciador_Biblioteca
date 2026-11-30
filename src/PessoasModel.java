/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.Connection;
import java.sql.DriverManager;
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
public class PessoasModel {
    
    static void create(PessoasBean p,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Pessoas (CPF,nome,telefone) VALUES(?,?,?)");
        st.setLong(1,p.getCPF());
        st.setString(2,p.getNome());
        st.setLong(3,p.getTelefone());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT CPF,nome,telefone FROM Pessoas";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new PessoasBean(result.getLong(1),result.getString(2),result.getLong(3)));
            }
        return list;
    }
    
}
