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
public class EditorasModel {
    
    static void create(EditorasBean e,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Editoras (CNPJ,nomeEditora) VALUES(?,?)");
        st.setLong(1,e.getCNPJ());
        st.setString(2,e.getNomeEditora());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT CNPJ, nomeEditora FROM Editoras";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new EditorasBean(result.getLong(1),result.getString(2)));
            }
        return list;
    }
}
