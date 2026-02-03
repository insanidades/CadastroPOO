package CadastroPOO.entidades;

import java.io.Serializable;

public class Pessoa implements Serializable {
    private int id;
    private String nome;

    public Pessoa() {}

    public Pessoa(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }

    //GetSetId
    public void setId(int id) {
        this.id = id;
    }
    public int getId(){
        return id;
    }
    
    //GetSetNome
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    
    public void exibir() {
       System.out.println("Seu ID é: " + id + "| Nome: " + nome);
    }
}
