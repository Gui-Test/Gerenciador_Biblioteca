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
public class EmprestamModel {
    
    static void create(EmprestamBean em,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO Emprestam (CPF,CodExemplar,DataRetirada,DataLimite,DataEntrega) VALUES(?,?,?,?,?)");
        st.setLong(1,em.getCPF());
        st.setInt(2,em.getCodExemplar());
        st.setDate(3,Date.valueOf(em.getDataRetirada()));
        st.setDate(4,Date.valueOf(em.getDataLimite()));
        if(em.getDataEntregue() != null){
            st.setDate(5,Date.valueOf(em.getDataEntregue()));
        }else{
            st.setNull(5,java.sql.Types.DATE);
        }
        st.execute();
        st.close();
    }
    
    static HashSet listAll(Connection con) throws SQLException {
        Statement st;
        HashSet list = new HashSet();
            st = con.createStatement();
            String sql = "SELECT e.CPF,e.CodExemplar,DataRetirada,DataEntrega,DataLimite,p.nome,l.nomeLivro"
                    + " FROM Emprestam e JOIN Pessoas p ON e.CPF=p.cpf"
                    + " JOIN Exemplares ex ON e.CodExemplar=ex.CodExemplar"
                    + " JOIN Livros l ON ex.codLivro=l.codLivro ";
            ResultSet result = st.executeQuery(sql);
            while(result.next()) {
                EmprestamBean em = new EmprestamBean(result.getLong(1),result.getInt(2),result.getString(3),
                                       result.getString(4),result.getString(5));
                PessoasBean p = new PessoasBean(1,result.getString(6),1);
                em.setPessoa(p);
                LivrosBean l = new LivrosBean(1,result.getString(7),1,1,1);
                em.setLivro(l);
                list.add(em);
            }
        return list;
    }
    
    static void delete(EmprestamBean em,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("DELETE FROM Emprestam WHERE CPF=? AND CodExemplar = ? AND DataRetirada = ?");
        st.setLong(1,em.getCPF());
        st.setInt(2,em.getCodExemplar());
        st.setDate(3,Date.valueOf(em.getDataRetirada()));
        
        st.execute();
        st.close();
    }
    
    static void update(EmprestamBean em,Connection con) throws SQLException{
        PreparedStatement st;
        st = con.prepareStatement("UPDATE Emprestam SET DataEntrega=? WHERE CPF=? AND CodExemplar = ? AND DataRetirada = ?");
        st.setDate(1,Date.valueOf(em.getDataEntregue()));
        st.setLong(2,em.getCPF());
        st.setInt(3,em.getCodExemplar());
        st.setDate(4,Date.valueOf(em.getDataRetirada()));
        
        st.execute();
        st.close();
    }
}
