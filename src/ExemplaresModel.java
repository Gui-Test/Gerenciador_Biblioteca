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
import java.sql.Date;
import java.util.HashSet;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author User
 */
public class ExemplaresModel {
    static void create(ExemplaresBean ex,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Exemplares (codExemplar,estado,dataAquisicao,codLivro) VALUES(?,?,?,?)");
        st.setInt(1,ex.getCodExemplar());
        st.setString(2,ex.getEstado());
        st.setDate(3,Date.valueOf(ex.getDataAquisicao()));
        st.setInt(4,ex.getCodLivro());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT codExemplar,estado,dataAquisicao,codLivro FROM Exemplares";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new ExemplaresBean(result.getInt(1),result.getString(2),result.getString(3),result.getInt(4)));
            }
        return list;
    }
    
    static HashSet listAllAvailable(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT ex.codExemplar,estado,dataAquisicao,l.codLivro,l.nomeLivro FROM Exemplares ex " +
            "JOIN Livros l ON l.codLivro=ex.codLivro " +
            "EXCEPT " +
            "SELECT ex.codExemplar,estado,dataAquisicao,l.codLivro,l.nomeLivro FROM Exemplares ex " +
            "RIGHT JOIN Emprestam em ON em.codExemplar=ex.codExemplar AND em.DataEntrega IS NULL " +
            "JOIN Livros l ON l.codLivro=ex.codLivro;";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                ExemplaresBean ex = new ExemplaresBean(result.getInt(1),result.getString(2),result.getString(3),result.getInt(4));
                LivrosBean l = new LivrosBean(1,result.getString(5),1,1,1);
                ex.setLivro(l);
                list.add(ex);
            }
        return list;
    }
}
