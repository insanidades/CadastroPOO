package CadastroPOO.model;

import CadastroPOO.entidades.PessoaFisica;

import java.io.*;
import java.util.ArrayList;

public class PessoaFisicaRepo{
    private ArrayList<PessoaFisica> pessoas;

    public PessoaFisicaRepo() {
        this.pessoas = new ArrayList<>();
    }

    //Inserir
    public void inserir(PessoaFisica pf) {
        pessoas.add(pf);
    }
    //Alterar
    public void alterar(int index, PessoaFisica pf) {
        pessoas.set(index, pf);
    }
    //Excluir por index
    public void excluir(int index) {
        pessoas.remove(index);
    }
    //Excluir por equals
    public void excluir(PessoaFisica pf) {
        pessoas.remove(pf);
    }
    //Get
    public PessoaFisica obter(int index) {
        return pessoas.get(index);
    }
    //GetAll
    public ArrayList<PessoaFisica> obterTodos() {
        return new ArrayList<>(pessoas);
    }
    //Busca o ID e retorna a pessoa
    public PessoaFisica buscarID(int id) {
        for (PessoaFisica pf : pessoas) {
            if (pf.getId() == id) {
                return pf;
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

        pessoas = (ArrayList<PessoaFisica>) in.readObject();
        in.close();
    }
}
