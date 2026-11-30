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
public class EscrevemController {
    
    public void createEscrevem(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para definir os livros escritos pelos autores: ");
        System.out.print("CodLivro: ");
        int CodLivro = input.nextInt();
        System.out.print("CodAutor: ");
        int CodAutor = input.nextInt();
   
        EscrevemBean es = new EscrevemBean(CodLivro,CodAutor);
        EscrevemModel.create(es, con);
        System.out.println("Autoria registrada com sucesso!");
    }
    
    void listarEscrevem(Connection con) throws SQLException {
        HashSet all = EscrevemModel.listAll(con);
        Iterator<EscrevemBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
}
