/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class LivrosBean {
    private int codLivro;
    private String nomeLivro;
    private int AnoPublicacao;
    private int codGenero;
    private long codEditora;
    
    private GenerosBean genero;
    private EditorasBean editora;

    public LivrosBean(int codLivro, String nomeLivro, int AnoPublicacao, int codGenero, long codEditora) {
        this.codLivro = codLivro;
        this.nomeLivro = nomeLivro;
        this.AnoPublicacao = AnoPublicacao;
        this.codGenero = codGenero;
        this.codEditora = codEditora;
    }

    public int getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(int codLivro) {
        this.codLivro = codLivro;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public int getAnoPublicacao() {
        return AnoPublicacao;
    }

    public void setAnoPublicacao(int AnoPublicacao) {
        this.AnoPublicacao = AnoPublicacao;
    }

    public int getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(int codGenero) {
        this.codGenero = codGenero;
    }

    public long getCodEditora() {
        return codEditora;
    }

    public void setCodEditora(long codEditora) {
        this.codEditora = codEditora;
    }

    public GenerosBean getGenero() {
        return genero;
    }

    public void setGenero(GenerosBean genero) {
        this.genero = genero;
    }

    public EditorasBean getEditora() {
        return editora;
    }

    public void setEditora(EditorasBean editora) {
        this.editora = editora;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(" codLivro= " + codLivro + " nomeLivro= " + nomeLivro + " AnoPublicacao= " + AnoPublicacao + 
                " codGenero= " + codGenero + " codEditora= " + codEditora);
        if(genero!=null)
            sb.append(" genero=" + genero.getNomeGenero());
        if(editora!=null)
            sb.append(" editora=" + editora.getNomeEditora());
        return sb.toString();
    }
    
    
    
    
}
