/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class ExemplaresBean {
    private int codExemplar;
    private String estado;
    private String dataAquisicao;
    private int codLivro;
    private LivrosBean livro;

    public ExemplaresBean(int codExemplar, String estado, String dataAquisicao, int codLivro) {
        this.codExemplar = codExemplar;
        this.estado = estado;
        this.dataAquisicao = dataAquisicao;
        this.codLivro = codLivro;
    }

    public int getCodExemplar() {
        return codExemplar;
    }

    public void setCodExemplar(int codExemplar) {
        this.codExemplar = codExemplar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(String dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public int getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(int codLivro) {
        this.codLivro = codLivro;
    }

    public LivrosBean getLivro() {
        return livro;
    }

    public void setLivro(LivrosBean livro) {
        this.livro = livro;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("codExemplar= " + codExemplar + " estado= " + estado + " dataAquisicao= " + dataAquisicao +
                " codLivro= " + codLivro);
        if(livro!=null)
            sb.append(" nomeLivro= " + livro.getNomeLivro());
        return sb.toString();
    }
    
    
}
