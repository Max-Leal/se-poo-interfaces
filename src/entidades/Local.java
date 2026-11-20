/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author max_a_silva
 */
public class Local {
    
    private String nome;
    private String endereco;
    private String nomeResponsavel;
    private String celularResponsavel;
    private String emailResponsavel;

    public Local(String nome, String endereco, String nomeResponsavel, String celularResponsavel, String emailResponsavel) {
        this.nome = nome;
        this.endereco = endereco;
        this.nomeResponsavel = nomeResponsavel;
        this.celularResponsavel = celularResponsavel;
        this.emailResponsavel = emailResponsavel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getNomeResponsavel() {
        return nomeResponsavel;
    }

    public void setNomeResponsavel(String nomeResponsavel) {
        this.nomeResponsavel = nomeResponsavel;
    }

    public String getCelularResponsavel() {
        return celularResponsavel;
    }

    public void setCelularResponsavel(String celularResponsavel) {
        this.celularResponsavel = celularResponsavel;
    }

    public String getEmailResponsavel() {
        return emailResponsavel;
    }

    public void setEmailResponsavel(String emailResponsavel) {
        this.emailResponsavel = emailResponsavel;
    }
    
    
}
