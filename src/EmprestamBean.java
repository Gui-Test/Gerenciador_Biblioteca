/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class EmprestamBean {
    private long CPF;
    private int codExemplar;
    private String dataRetirada;
    private String dataEntregue;
    private String dataLimite;
    
    private PessoasBean pessoa;
    private ExemplaresBean exemplar;
    private LivrosBean livro;

    public EmprestamBean(long CPF, int codExemplar, String dataRetirada, String dataEntregue, String dataLimite) {
        this.CPF = CPF;
        this.codExemplar = codExemplar;
        this.dataRetirada = dataRetirada;
        this.dataEntregue = dataEntregue;
        this.dataLimite = dataLimite;
    }

    public long getCPF() {
        return CPF;
    }

    public void setCPF(long CPF) {
        this.CPF = CPF;
    }

    public int getCodExemplar() {
        return codExemplar;
    }

    public void setCodExemplar(int codExemplar) {
        this.codExemplar = codExemplar;
    }

    public String getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(String dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public String getDataEntregue() {
        return dataEntregue;
    }

    public void setDataEntregue(String dataEntregue) {
        this.dataEntregue = dataEntregue;
    }

    public String getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(String dataLimite) {
        this.dataLimite = dataLimite;
    }

    public PessoasBean getPessoa() {
        return pessoa;
    }

    public void setPessoa(PessoasBean pessoa) {
        this.pessoa = pessoa;
    }

    public ExemplaresBean getExemplar() {
        return exemplar;
    }

    public void setExemplar(ExemplaresBean exemplar) {
        this.exemplar = exemplar;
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
        sb.append(" CPF= " + CPF + " codExemplar= " + codExemplar + " dataRetirada= " + dataRetirada + 
                " dataEntregue= " + dataEntregue + " dataLimite= " + dataLimite);
        if(pessoa!=null)
            sb.append(" nome= " + pessoa.getNome());
        if(livro!=null)
            sb.append(" livro= " + livro.getNomeLivro());
        return sb.toString();
    }
    
    
}
