/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class EscrevemBean {
    private int codLivro;
    private int codAutor;
    private LivrosBean livro;
    private AutoresBean autor;

    public EscrevemBean(int codLivro, int codAutor) {
        this.codLivro = codLivro;
        this.codAutor = codAutor;
    }

    public int getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(int codLivro) {
        this.codLivro = codLivro;
    }

    public int getCodAutor() {
        return codAutor;
    }

    public void setCodAutor(int codAutor) {
        this.codAutor = codAutor;
    }

    public LivrosBean getLivro() {
        return livro;
    }

    public void setLivro(LivrosBean livro) {
        this.livro = livro;
    }

    public AutoresBean getAutor() {
        return autor;
    }

    public void setAutor(AutoresBean autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(" codLivro= " + codLivro + " codAutor= " + codAutor);
        if(livro!=null)
            sb.append(" nomeLivro= " + livro.getNomeLivro());
        if(autor!=null)
            sb.append(" nomeAutor= " + autor.getNomeAutor());
        return sb.toString();
    }
    
    
}
