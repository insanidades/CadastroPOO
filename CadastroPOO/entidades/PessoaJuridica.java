package CadastroPOO.entidades;

import java.io.Serializable;

public class PessoaJuridica extends Pessoa implements Serializable {
    private String cnpj;

    public PessoaJuridica(){
        super();
    }

    public PessoaJuridica(String nome, String cnpj, int id) {
        super(nome, id);
        this.cnpj = cnpj;
    }

    //GetSetCNPJ
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getCnpj() {
        return cnpj;
    }

    @Override
    public void exibir() {
        System.out.println("=================================" + "\nID: " + getId() + "\nRazão Social: " + getNome() + "\nCNPJ: " + cnpj);
    }
}
