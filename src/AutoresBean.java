/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class AutoresBean {
    private int CodAutor;
    private String nomeAutor;

    public AutoresBean(int CodAutor, String nomeAutor) {
        this.CodAutor = CodAutor;
        this.nomeAutor = nomeAutor;
    }

    public int getCodAutor() {
        return CodAutor;
    }

    public void setCPFAutor(int CodAutor) {
        this.CodAutor = CodAutor;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    @Override
    public String toString() {
        return " CodAutor= " + CodAutor + " nomeAutor= " + nomeAutor;
    }
    
    
}
