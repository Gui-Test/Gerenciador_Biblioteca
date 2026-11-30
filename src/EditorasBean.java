/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class EditorasBean {
    private long CNPJ;
    private String nomeEditora;

    public EditorasBean(long CNPJ, String nomeEditora) {
        this.CNPJ = CNPJ;
        this.nomeEditora = nomeEditora;
    }
    
    public long getCNPJ() {
        return CNPJ;
    }

    public void setCNPJ(long CNPJ) {
        this.CNPJ = CNPJ;
    }

    public String getNomeEditora() {
        return nomeEditora;
    }

    public void setNomeEditora(String nomeEditora) {
        this.nomeEditora = nomeEditora;
    }

    @Override
    public String toString() {
        return " CNPJ= " + CNPJ + " nomeEditora= " + nomeEditora;
    }
    
    
}
