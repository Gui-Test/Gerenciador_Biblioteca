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
                System.out.println(" ");
                switch (op) {
                    case 1: new PessoasController().createPessoas(con);
                            break;
                    case 2: new PessoasController().listarPessoas(con);
                            break;
                    case 3: new EmprestamController().createEmprestam(con);
                            break;
                    case 4: new EmprestamController().listarEmprestam(con);
                            break;
                    case 5:    new EmprestamController().updateEmprestam(con);
                            break;
                    case 6: new EmprestamController().deleteEmprestam(con);
                            break;
                    case 7: new ExemplaresController().createExemplares(con);
                            break;
                    case 8: new ExemplaresController().listarExemplares(con);
                            break;
                    case 9: new ExemplaresController().listarExemplaresDispo(con);
                            break;
                    case 10: new AutoresController().createAutores(con);
                             break;
                    case 11: new AutoresController().listarAutores(con);
                             break;
                    case 12: new EditorasController().createEditoras(con);
                             break;
                    case 13: new EditorasController().listarEditoras(con); 
                             break;
                    case 14: new GenerosController().createGeneros(con);
                             break;        
                    case 15: new GenerosController().listarGeneros(con);
                             break;        
                    case 16: new LivrosController().createLivros(con);
                             break; 
                    case 17: new LivrosController().listarLivros(con);
                        break;
                    case 18: new EscrevemController().createEscrevem(con);
                        break;
                    case 19: new EscrevemController().listarEscrevem(con);
                        break;
                }
            }catch(SQLException ex) {
                //ex.printStackTrace();
                System.out.println(ex.getMessage());
                continue;
            }
            Scanner input = new Scanner(System.in);
            System.out.println(" ");
            //System.out.println("Digite qualquer simbolo para continuar...");
            
        } while(op>0 && op<20);  
        con.close();
    }    
    
    private static int menu() {
        System.out.println("");
        System.out.println("Informe o numero da opcao que desejas executar: ");
        System.out.println("//---------------------- Funcoes Essenciais ----------------------//");
        System.out.println("1 - Cadastrar Pessoa            2 - Exibir pessoas");
        System.out.println("3 - Registrar Emprestimo        4 - Listar Emprestimos(com Pessoas e Livros)");
        System.out.println("5 - Entrega de Emprestimo       6 - Remover Emprestimo");
        System.out.println("7 - Adicionar Exemplar          8 - Listar todos os Exemplares");
        System.out.println("9 - Exibir Exemplares disponiveis");
        System.out.println("");
        System.out.println("//---------------------- Adicionar e Listar ----------------------//");
        System.out.println("10 - Adicionar Autor             11 - Listar Autores");
        System.out.println("12 - Adicionar Editora           13 - Listar Editoras");
        System.out.println("14 - Adicionar Genero            15 - Listar Generos");
        System.out.println("16 - Adicionar Livro             17 - Listar Livros");
        System.out.println("18 - Registrar Autoria           19 - Exibir Autoria");
        System.out.println("");
        System.out.println("//---------------------------------------------------------------//");
        System.out.println("Digite qualquer outro valor para sair");
        System.out.print("Sua opcao: ");
        Scanner input = new Scanner(System.in);
        System.out.println(" ");
        return input.nextInt();
    }
}
