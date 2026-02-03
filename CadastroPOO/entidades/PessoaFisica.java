package CadastroPOO.entidades;

import java.io.Serializable;

public class PessoaFisica extends Pessoa implements Serializable {
    private String cpf;
    private int idade;

    public PessoaFisica() {
        super();
    }

    public PessoaFisica(String nome, int idade, String cpf, int id) {
        super(nome, id);
        this.cpf = cpf;
        this.idade = idade;
    }

    @Override
    public void exibir() {
        System.out.println("=================================" + "\nID: " + getId() + "\nNome: " + getNome() + "\nCPF: " + cpf +  "\nIdade: " + idade);
    }


    //GetSetIdade
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public int getIdade() {
        return idade;
    }

    //GetSetCPF
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getCpf() {
        return cpf;
    }
}
