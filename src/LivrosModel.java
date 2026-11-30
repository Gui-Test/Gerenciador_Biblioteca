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
public class LivrosModel {
    static void create(LivrosBean l,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Livros (codLivro,nomeLivro,anoPublicacao,codGenero,CNPJEditora) VALUES(?,?,?,?,?)");
        st.setInt(1,l.getCodLivro());
        st.setString(2,l.getNomeLivro());
        st.setInt(3,l.getAnoPublicacao());
        st.setInt(4,l.getCodGenero());
        st.setLong(5,l.getCodEditora());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT codLivro,nomeLivro,anoPublicacao,codGenero,CNPJEditora FROM Livros";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new LivrosBean(result.getInt(1),result.getString(2),result.getInt(3),result.getInt(4),result.getLong(5)));
            }
        return list;
    }
}
