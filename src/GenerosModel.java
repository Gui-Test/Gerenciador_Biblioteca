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
public class GenerosModel {
    
    static void create(GenerosBean g,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Generos (CodGenero,nomeGenero) VALUES(?,?)");
        st.setInt(1,g.getCodGenero());
        st.setString(2,g.getNomeGenero());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT CodGenero, nomeGenero FROM Generos";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new EditorasBean(result.getInt(1),result.getString(2)));
            }
        return list;
    }
    
}
