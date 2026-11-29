/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class EditorasBean {
    private int CNPJ;
    private String nomeEditora;

    public EditorasBean(int CNPJ, String nomeEditora) {
        this.CNPJ = CNPJ;
        this.nomeEditora = nomeEditora;
    }
    
    public int getCNPJ() {
        return CNPJ;
    }

    public void setCNPJ(int CNPJ) {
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
