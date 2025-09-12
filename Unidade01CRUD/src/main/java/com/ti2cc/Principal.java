package com.ti2cc;

import java.util.List;
import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();
        int opcao = 0;

        do {
            mostrarMenu();
            try {
                String linha = sc.nextLine();
                opcao = Integer.parseInt(linha);
            } catch (Exception e) {
                System.out.println("Opção inválida!");
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    List<Produto> lista = dao.listarProdutos();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        for (Produto p : lista) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Preço: ");
                    double preco = Double.parseDouble(sc.nextLine());
                    System.out.print("Quantidade: ");
                    int quantidade = Integer.parseInt(sc.nextLine());

                    Produto novo = new Produto(nome, preco, quantidade);
                    if (dao.inserirProduto(novo)) {
                        System.out.println("Inserido com id: " + novo.getId());
                    } else {
                        System.out.println("Falha ao inserir.");
                    }
                    break;

                case 3:
                    System.out.print("Id para excluir: ");
                    int idExcluir = Integer.parseInt(sc.nextLine());
                    if (dao.excluirProduto(idExcluir)) {
                        System.out.println("Excluído com sucesso.");
                    } else {
                        System.out.println("Falha ao excluir.");
                    }
                    break;

                case 4:
                    System.out.print("Id para atualizar: ");
                    int idAtualizar = Integer.parseInt(sc.nextLine());
                    System.out.print("Novo nome: ");
                    String nomeNovo = sc.nextLine();
                    System.out.print("Novo preço: ");
                    double precoNovo = Double.parseDouble(sc.nextLine());
                    System.out.print("Nova quantidade: ");
                    int qtdNova = Integer.parseInt(sc.nextLine());

                    Produto pAtual = new Produto(idAtualizar, nomeNovo, precoNovo, qtdNova);
                    if (dao.atualizarProduto(pAtual)) {
                        System.out.println("Atualizado com sucesso.");
                    } else {
                        System.out.println("Falha ao atualizar.");
                    }
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 5);

        IO_pause("Aperte ENTER para continuar"); // encerrar
    }

    private static void mostrarMenu() {
        System.out.println("---- MENU CRUD ----");
        System.out.println("1) Listar");
        System.out.println("2) Inserir");
        System.out.println("3) Excluir");
        System.out.println("4) Atualizar");
        System.out.println("5) Sair");
        System.out.print("Escolha: ");
    }

    public static void IO_pause(String msg) {
        System.out.println(msg);
        sc.nextLine();
    }
}
