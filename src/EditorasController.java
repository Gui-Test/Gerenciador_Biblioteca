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
public class EditorasController {
    
    public void createEditoras(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira os dados para adicionar uma nova Editora: ");
        System.out.print("CNPJ: ");
        long CNPJ = input.nextLong();
        input.nextLine();
        System.out.print("Nome da Editora: ");
        String nomeEditora = input.nextLine();
   
        EditorasBean e = new EditorasBean(CNPJ,nomeEditora);
        EditorasModel.create(e, con);
        System.out.println("Editora adicionada com sucesso!");
    }
    
    void listarEditoras(Connection con) throws SQLException {
        HashSet all = EditorasModel.listAll(con);
        Iterator<EditorasBean> it = all.iterator();
        while(it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }
    
}
