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
public class AutoresController {
    
    public void createAutores(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para adicionar um novo Autor: ");
        System.out.print("CodAutor: ");
        int codAutor = input.nextInt();
        input.nextLine();
        System.out.print("Nome do Autor: ");
        String nomeAutor = input.nextLine();
   
        AutoresBean a = new AutoresBean(codAutor,nomeAutor);
        AutoresModel.create(a, con);
        System.out.println("Autor adicionado com sucesso!");
    }
    
    void listarAutores(Connection con) throws SQLException {
        HashSet all = AutoresModel.listAll(con);
        Iterator<AutoresBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
}
