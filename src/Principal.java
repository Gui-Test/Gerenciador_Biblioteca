/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author rebeca
 */
public class Principal {

    public static void main(String[] args) throws SQLException {
        Conexao c = new Conexao();
        Connection con = c.getConnection();
        int op = 0;
        do{
            op = menu();
            try {
                switch (op) {
                    case 1: new PessoasController().createPessoas(con);
                            break;
                    case 2: new EmprestamController().createEmprestam(con);
                            break;
                    case 3: new AutoresController().createAutores(con);
                            break;
                    case 4: new EscrevemController().createEscrevem(con);
                            break;
                    case 5: new ExemplaresController().createExemplares(con);
                            break;
                    case 6: new EditorasController().createEditoras(con);
                            break;
                    case 7: new GenerosController().createGeneros(con);
                            break;
                    case 8: new LivrosController().createLivros(con);
                            break;
                    case 9: new PessoasController().listarPessoas(con);
                            break;
                    case 10: new EmprestamController().listarEmprestam(con);
                            break;
                    case 11: new AutoresController().listarAutores(con);
                            break;
                    case 12: new EscrevemController().listarEscrevem(con);
                            break;
                    case 13: new ExemplaresController().listarExemplares(con);
                            break;
                    case 14: new EditorasController().listarEditoras(con);
                            break;        
                    case 15: new GenerosController().listarGeneros(con);
                            break;        
                    case 16: new LivrosController().listarLivros(con);
                            break;        
                }
            }catch(SQLException ex) {
                //ex.printStackTrace();
                System.out.println(ex.getMessage());
                continue;
            }
            Scanner input = new Scanner(System.in);
            System.out.println(" ");
            System.out.println("Digite qualquer simbolo para continuar...");
            input.next();
        } while(op>0 && op<16);  
        con.close();
    }    
    
    private static int menu() {
        System.out.println("");
        System.out.println("Informe o numero da opcao que desejas executar: ");
        System.out.println("1 - Cadastrar Pessoa");
        System.out.println("2 - Registrar Emprestimo");
        System.out.println("3 - Adicionar Autor");
        System.out.println("4 - Registrar Autoria");
        System.out.println("5 - Adicionar Exemplar");
        System.out.println("6 - Adicionar Editora");
        System.out.println("7 - Adicionar Genero");
        System.out.println("8 - Adicionar Livro");
        System.out.println("//----------------------//");
        System.out.println("9 - Exibir pessoas");
        System.out.println("10 - Listar emprestimos");
        System.out.println("11 - Listar Autores");
        System.out.println("12 - Exibir Autoria");
        System.out.println("13 - Listar Exemplares");
        System.out.println("14 - Listar Editoras");
        System.out.println("15 - Listar Generos");
        System.out.println("16 - Listar Livros");
        System.out.println("Digite qualquer outro valor para sair");
        System.out.print("Sua opcao: ");
        Scanner input = new Scanner(System.in);
        System.out.println(" ");
        return input.nextInt();
    }
}
