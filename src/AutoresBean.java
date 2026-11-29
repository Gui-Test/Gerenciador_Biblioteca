/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class AutoresBean {
    private int CPFAutor;
    private String nomeAutor;

    public AutoresBean(int CPFAutor, String nomeAutor) {
        this.CPFAutor = CPFAutor;
        this.nomeAutor = nomeAutor;
    }

    public int getCPFAutor() {
        return CPFAutor;
    }

    public void setCPFAutor(int CPFAutor) {
        this.CPFAutor = CPFAutor;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    @Override
    public String toString() {
        return " CPFAutor= " + CPFAutor + " nomeAutor= " + nomeAutor;
    }
    
    
}
