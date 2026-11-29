/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class GenerosBean {
    private int codGenero;
    private String nomeGenero; 
    
    public GenerosBean(int codGenero, String nomeGenero) {
        this.codGenero = codGenero;
        this.nomeGenero = nomeGenero;
    }

    public int getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(int codGenero) {
        this.codGenero = codGenero;
    }

    public String getNomeGenero() {
        return nomeGenero;
    }

    public void setNomeGenero(String nomeGenero) {
        this.nomeGenero = nomeGenero;
    }

    @Override
    public String toString() {
        return " codGenero= " + codGenero + " nomeGenero= " + nomeGenero;
    }
    
}
