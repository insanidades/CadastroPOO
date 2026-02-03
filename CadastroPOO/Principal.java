package CadastroPOO;

import CadastroPOO.entidades.PessoaFisica;
import CadastroPOO.entidades.PessoaJuridica;
import CadastroPOO.model.PessoaFisicaRepo;
import CadastroPOO.model.PessoaJuridicaRepo;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        PessoaFisicaRepo repo1 = new PessoaFisicaRepo();
        PessoaJuridicaRepo repo2 = new PessoaJuridicaRepo();
        int entry, id;
        int idade = 0;
        String fouj, texto, prefixo;
        do {
            System.out.println("=================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo ID");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("=================================");
            entry = entrada.nextInt();
            switch (entry) {
                case 1:
                    System.out.println("F - Pessoa Física | J - Pessoa Jurídica");
                    fouj = entrada.next().toUpperCase();

                    if (fouj.equals("F")) {
                        do {
                            System.out.println("Insira o ID da pessoa:");
                            texto = entrada.next();

                            if (!texto.chars().allMatch(Character::isDigit)) {
                                System.out.println("ERRO: Apenas números permitidos.");
                                continue;
                            }
                            id = Integer.parseInt(texto);
                            break;
                        } while (true);
                        entrada.nextLine();

                        System.out.println("Insira os dados... \nNome:");
                        String nome = entrada.nextLine();
                        do {
                            System.out.println("Idade:");
                            texto = entrada.next();
                            if (!texto.chars().allMatch(Character::isDigit)) {
                                System.out.println("ERRO: Apenas números permitidos.");
                                continue;
                            }
                            idade = Integer.parseInt(texto);
                            break;
                        } while (true);

                        System.out.println("CPF: ");
                        String cpf = entrada.next();

                        PessoaFisica pf = new PessoaFisica(nome, idade, cpf, id);
                        System.out.println("Pessoa Física inserida!");
                        repo1.inserir(pf);
                    } else if (fouj.equals("J")) {
                        do {
                            System.out.println("Insira o ID da PJ:");
                            texto = entrada.next();

                            if (!texto.chars().allMatch(Character::isDigit)) {
                                System.out.println("ERRO: Apenas números permitidos.");
                                continue;
                            }
                            id = Integer.parseInt(texto);
                            break;
                        } while (true);
                        entrada.nextLine();

                        System.out.println("Insira os dados... \nRazão Social:");
                        String nome = entrada.nextLine();

                        System.out.println("CNPJ: ");
                        String cnpj = entrada.next();

                        PessoaJuridica pj = new PessoaJuridica(nome, cnpj, id);
                        System.out.println("Pessoa Jurídica inserida!");
                        repo2.inserir(pj);
                    }
                    break;
                case 2:
                    System.out.println("F - Pessoa Física | J - Pessoa Jurídica");
                    fouj = entrada.next().toUpperCase();
                    do {
                        System.out.println("Insira o ID que deseja alterar:");
                        texto = entrada.next();

                        if (!texto.chars().allMatch(Character::isDigit)) {
                            System.out.println("ERRO: Apenas números permitidos.");
                            continue;
                        }
                        id = Integer.parseInt(texto);
                        break;
                    } while (true);
                    entrada.nextLine();

                    if (fouj.equals("F")) {
                        PessoaFisica pf = repo1.buscarID(id);
                        if (pf != null) {
                            pf.exibir();
                            System.out.print("Insira o novo nome: ");
                            pf.setNome(entrada.nextLine());

                            do {
                                System.out.print("Insira a nova idade: ");
                                texto = entrada.next();
                                if (!texto.chars().allMatch(Character::isDigit)) {
                                    System.out.println("ERRO: Apenas números permitidos.");
                                    continue;
                                }
                                pf.setIdade(Integer.parseInt(texto));
                                break;
                            } while (true);

                            System.out.print("Insira novo CPF: ");
                            pf.setCpf(entrada.next());
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    } else if (fouj.equals("J")) {
                        PessoaJuridica pj = repo2.buscarID(id);
                        if (pj != null) {
                            pj.exibir();
                            System.out.println("Insira a nova Razão Social: ");
                            pj.setNome(entrada.nextLine());

                            System.out.println("Insira o novo CNPJ: ");
                            pj.setCnpj(entrada.next());
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    }
                    break;
                case 3:
                    System.out.println("F - Pessoa Física | J - Pessoa Jurídica");
                    fouj = entrada.next().toUpperCase();
                    do {
                        System.out.println("Insira o ID que deseja remover:");
                        texto = entrada.next();

                        if (!texto.chars().allMatch(Character::isDigit)) {
                            System.out.println("ERRO: Apenas números permitidos.");
                            continue;
                        }
                        id = Integer.parseInt(texto);
                        break;
                    } while (true);

                    if (fouj.equals("F")) {
                        PessoaFisica pf = repo1.buscarID(id);
                        if (pf != null) {
                            repo1.excluir(pf);
                            System.out.println("Pessoa excluída com sucesso!");
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    } else if (fouj.equals("J")) {
                        PessoaJuridica pj = repo2.buscarID(id);
                        if (pj != null) {
                            repo2.excluir(pj);
                            System.out.println("PJ excluído com sucesso!");
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    }
                    break;
                case 4:
                    System.out.println("F - Pessoa Física | J - Pessoa Jurídica");
                    fouj = entrada.next().toUpperCase();

                    do {
                        System.out.println("Insira o ID que deseja obter:");
                        texto = entrada.next();

                        if (!texto.chars().allMatch(Character::isDigit)) {
                            System.out.println("ERRO: Apenas números permitidos.");
                            continue;
                        }
                        id = Integer.parseInt(texto);
                        break;
                    } while (true);

                    if (fouj.equals("F")) {
                        PessoaFisica pf = repo1.buscarID(id);
                        if (pf != null) {
                            pf.exibir();
                        } else {
                            System.out.println("ID não encontrado.");
                        }

                    } else if (fouj.equals("J")) {
                        PessoaJuridica pj = repo2.buscarID(id);
                        if (pj != null) {
                            pj.exibir();
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("F - Pessoa Física | J - Pessoa Jurídica");
                    fouj = entrada.next().toUpperCase();

                    if (fouj.equals("F")) {
                        ArrayList<PessoaFisica> pessoas = repo1.obterTodos();
                        for (PessoaFisica pessoa : pessoas) {
                            pessoa.exibir();
                        }
                    } else if (fouj.equals("J")) {
                        ArrayList<PessoaJuridica> pessoas = repo2.obterTodos();
                        for (PessoaJuridica pessoa : pessoas) {
                            pessoa.exibir();
                        }
                    }
                    break;
                case 6:
                    System.out.println("Insira o nome do arquivo que deseja salvar:");
                    prefixo = entrada.next();

                    try {
                        repo1.persistir(prefixo + ".fisica.bin");
                        System.out.println("Dados de Pessoa Física Armazenados.");
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar.");
                    }
                    try {
                        repo2.persistir(prefixo + ".juridica.bin");
                        System.out.println("Dados de Pessoa Jurídica Armazenados.");
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar.");
                    }
                    break;
                case 7:
                    System.out.println("Insira o nome do arquivo que deseja recuperar:");
                    prefixo = entrada.next();

                    try {
                        repo1.recuperar(prefixo + ".fisica.bin");
                        System.out.println("Dados de Pessoa Física Recuperados.");
                    } catch (Exception e) {
                        System.out.println("Erro ao recuperar.");
                    }
                    try {
                        repo2.recuperar(prefixo + ".juridica.bin");
                        System.out.println("Dados de Pessoa Jurídica Recuperados.");
                    } catch (Exception e) {
                        System.out.println("Erro ao recuperar.");
                    }

                    for (PessoaFisica pf : repo1.obterTodos()) {
                        pf.exibir();
                    }
                    for (PessoaJuridica pj : repo2.obterTodos()) {
                        pj.exibir();
                    }
                    break;
                }
        } while (entry != 0);

        //PessoaFisica pf1 = new PessoaFisica("Ana", 25, "11111111111", 1);
        //PessoaFisica pf2 = new PessoaFisica("Carlos", 52, "22222222222", 2);
        //repo1.inserir(pf1);
        //repo1.inserir(pf2);

        //PessoaJuridica pj1 = new PessoaJuridica("XPTO Sales", "33333333333333", 3);
        //PessoaJuridica pj2 = new PessoaJuridica("XPTO Solutions", "44444444444444", 4);
        //repo3.inserir(pj1);
        //repo3.inserir(pj2);
    }
}
