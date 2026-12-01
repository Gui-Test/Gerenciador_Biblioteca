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
public class LivrosController {
    
    public void createLivros(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para adicionar um Livro: ");
        System.out.print("codLivro: ");
        int codLivro = input.nextInt();
        input.nextLine();
        System.out.print("Nome do Livro: ");
        String nomeLivro = input.nextLine();
        System.out.print("Ano de Publicacao: ");
        int anoPublicacao = input.nextInt();
        System.out.print("CNPJ Editora: ");
        long codEditora = input.nextLong();
        System.out.print("CodGenero: ");
        int codGenero = input.nextInt();
        System.out.print("CodAutor: ");
        int codAutor = input.nextInt();
        
   
        LivrosBean l = new LivrosBean(codLivro,nomeLivro,anoPublicacao,codGenero,codEditora);
        EscrevemBean es = new EscrevemBean(codLivro,codAutor);
        LivrosModel.create(l, con);
        EscrevemModel.create(es, con);
        System.out.println("Livro adicionado com sucesso!");
        
    }
    
    void listarLivros(Connection con) throws SQLException {
        HashSet all = LivrosModel.listAll(con);
        Iterator<LivrosBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
}
