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
public class PessoasController {
    
    public void createPessoas(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para cadastrar uma Pessoa: ");
        System.out.print("CPF: ");
        long CPF = input.nextLong();
        input.nextLine();
        System.out.print("Nome: ");
        String nome = input.nextLine();
        System.out.print("Telefone: ");
        long telefone = input.nextLong();
   
        PessoasBean p = new PessoasBean(CPF,nome,telefone);
        PessoasModel.create(p, con);
        System.out.println("Pessoa cadastrada com sucesso!");
    }
    
    void listarPessoas(Connection con) throws SQLException {
        HashSet all = PessoasModel.listAll(con);
        Iterator<PessoasBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
}
