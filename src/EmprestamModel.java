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
public class EmprestamModel {
    
    static void create(EmprestamBean em,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Emprestam (CPF,CodExemplar,DataRetirada,DataLimite,DataEntrega) VALUES(?,?,?,?,?)");
        st.setLong(1,em.getCPF());
        st.setInt(2,em.getCodExemplar());
        st.setString(3,em.getDataRetirada());
        st.setString(4,em.getDataLimite());
        st.setString(5,em.getDataEntregue());
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT CPF,CodExemplar,DataRetirada,DataLimite,DataEntrega FROM Emprestam";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                list.add(new EmprestamBean(result.getInt(1),result.getInt(2),result.getString(3),result.getString(4),result.getString(5)));
            }
        return list;
    }
}
