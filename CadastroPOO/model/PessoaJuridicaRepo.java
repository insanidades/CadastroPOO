package CadastroPOO.model;

import CadastroPOO.entidades.PessoaJuridica;

import java.io.*;
import java.util.ArrayList;

public class PessoaJuridicaRepo {
    private ArrayList<PessoaJuridica> pessoas;

    public PessoaJuridicaRepo() {
        this.pessoas = new ArrayList<>();
    }

    //Inserir
    public void inserir(PessoaJuridica pj) {
        pessoas.add(pj);
    }
    //Alterar
    public void alterar(int index, PessoaJuridica pj) {
        pessoas.set(index, pj);
    }
    //Excluir por index
    public void excluir(int index) {
        pessoas.remove(index);
    }
    //Excluir por equals
    public void excluir(PessoaJuridica pj) {
        pessoas.remove(pj);
    }
    //Get
    public PessoaJuridica obter(int index) {
        return pessoas.get(index);
    }
    //GetAll
    public ArrayList<PessoaJuridica> obterTodos() {
        return new ArrayList<>(pessoas);
    }
    //Busca o ID e retorna a pessoa
    public PessoaJuridica buscarID(int id) {
        for (PessoaJuridica pj : pessoas) {
            if (pj.getId() == id) {
                return pj;
            }
        }
        return null;
    }
    //Serializable Persist/Get
    public void persistir(String arquivo)
            throws IOException {

        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(arquivo));

        out.writeObject(pessoas);
        out.close();
    }
    public void recuperar(String arquivo)
            throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo));

        pessoas = (ArrayList<PessoaJuridica>) in.readObject();
        in.close();
    }
}
