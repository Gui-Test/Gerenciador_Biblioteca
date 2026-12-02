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
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class EmprestamController {
    
    public void createEmprestam(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para registrar um Emprestimo: ");
        System.out.print("CPF: ");
        long CPF = input.nextLong();
        System.out.print("CodExemplar: ");
        int codExemplar = input.nextInt();
        System.out.print("Data de Retirada: ");
        String dataRetirada = input.next();
        System.out.print("Data Limite: ");
        String dataLimite = input.next();
   
        EmprestamBean em = new EmprestamBean(CPF,codExemplar,dataRetirada,null,dataLimite);
        EmprestamModel.create(em, con);
        System.out.println("Emprestimo cadastrado com sucesso!");
    }
    
    void listarEmprestam(Connection con) throws SQLException {
        HashSet all = EmprestamModel.listAll(con);
        Iterator<EmprestamBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
    public void deleteEmprestam(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para localizar o Emprestimo: ");
        System.out.print("CPF: ");
        long CPF = input.nextLong();
        System.out.print("CodExemplar: ");
        int codExemplar = input.nextInt();
        System.out.print("Data de Retirada: ");
        String dataRetirada = input.next();
   
        EmprestamBean em = new EmprestamBean(CPF,codExemplar,dataRetirada,null,null);
        EmprestamModel.delete(em, con);
        System.out.println("Emprestimo deletado com sucesso!");
    }
    
    public void updateEmprestam(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para localizar o Emprestimo: ");
        System.out.print("CPF: ");
        long CPF = input.nextLong();
        System.out.print("CodExemplar: ");
        int codExemplar = input.nextInt();
        System.out.print("Data de Retirada: ");
        String dataRetirada = input.next();
        System.out.print("Insira a data de devolucao do livro: ");
        String dataEntrega = input.next();
   
        EmprestamBean em = new EmprestamBean(CPF,codExemplar,dataRetirada,dataEntrega,null);
        EmprestamModel.update(em, con);
        System.out.println("Emprestimo atualizado com sucesso!");
    }
}
