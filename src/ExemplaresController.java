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
public class ExemplaresController {
    
    public void createExemplares(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para adicionar um exemplar: ");
        System.out.print("CodExemplar: ");
        int CodExemplar = input.nextInt();
        input.nextLine();
        System.out.print("Estado: ");
        String estado = input.nextLine();
        System.out.print("Data de Aquisicao: ");
        String dataAquisicao = input.next();
        System.out.print("CodLivro: ");
        int CodLivro = input.nextInt();
   
        ExemplaresBean ex = new ExemplaresBean(CodExemplar,estado,dataAquisicao ,CodLivro);
        ExemplaresModel.create(ex, con);
        System.out.println("Exemplar registrado com sucesso!");
    }
    
    void listarExemplares(Connection con) throws SQLException {
        HashSet all = ExemplaresModel.listAll(con);
        Iterator<ExemplaresBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
    void listarExemplaresDispo(Connection con) throws SQLException {
        HashSet all = ExemplaresModel.listAllAvailable(con);
        Iterator<ExemplaresBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
}
