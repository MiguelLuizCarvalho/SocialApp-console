package SocialApp.main;
import SocialApp.util.EmailValidator;
import SocialApp.model.User;
import SocialApp.service.idSearch;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        ArrayList<User.Conta> usersCadastrados = new ArrayList<>();
        int option = 0;

        while (option != 6) {
            System.out.println("1 - Criar Conta (Máx 10)");
            System.out.println("2 - Ver Contas");
            System.out.println("3 - Remover Conta");
            System.out.println("4 - Seguir Conta");
            System.out.println("5 - Parar de seguir");
            System.out.println("6 - Ver seguidores");
            System.out.println("7 - Sair");
            System.out.print("Escolha: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    if (usersCadastrados.size() >= 10) {
                        System.out.println("Limite de 10 pessoas atingido!");

                    } else {
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        if (EmailValidator.emailValido(email) && nome.length() >= 3) {
                            int randomId = 100000000 + random.nextInt(900000000);

                            User.Conta novaConta = new User.Conta(nome, email, randomId);
                            usersCadastrados.add(novaConta);

                            System.out.println("Conta cadastrada! ID: " + novaConta.id);
                            System.out.println("Nome do User: " + novaConta.nome);
                        } else {
                            System.out.println("Dados inválidos.");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE USUÁRIOS ---");
                    if (usersCadastrados.isEmpty()) System.out.println("Nenhuma conta.");
                    for (User.Conta c : usersCadastrados) {
                        System.out.println("ID: " + c.id + " | Nome: " + c.nome);
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID da conta para remover: ");
                    int idRemover = sc.nextInt();

                    User.Conta contaParaRemover = idSearch.buscarPorId(usersCadastrados, idRemover);

                    if (contaParaRemover != null) {
                        usersCadastrados.remove(contaParaRemover);
                        System.out.println("Usuario " + contaParaRemover.nome + " removido!");
                    } else {
                        System.out.println(" ID não encontrado!");
                    }
                    break;

                case 4:
                    System.out.print("Digite o SEU ID: ");
                    int meuId = sc.nextInt();
                    System.out.print("Digite o ID da pessoa que você quer seguir: ");
                    int idParaSeguir = sc.nextInt();

                    User.Conta pessoaParaSeguir = idSearch.buscarPorId(usersCadastrados, idParaSeguir);

                    if (pessoaParaSeguir != null) {
                        pessoaParaSeguir.followers.add(meuId);
                        System.out.println("Você está seguindo " + pessoaParaSeguir.nome + "!");
                        System.out.println("Total de seguidores do user " + pessoaParaSeguir.nome + ": " + pessoaParaSeguir.followers.size());

                        System.out.println("Pessoas que você está seguindo: " + pessoaParaSeguir.nome);
                    } else {
                        System.out.println(" ID não encontrado!");
                    }
                    break;

                case 5:
                    System.out.print("Digite o SEU ID: ");
                    int meuIdUnfollow = sc.nextInt();
                    System.out.print("Digite o ID da pessoa que você quer parar de seguir: ");
                    int idDeixarSeguir = sc.nextInt();

                    User.Conta idUnfollow = idSearch.buscarPorId(usersCadastrados, idDeixarSeguir);

                    if (idUnfollow != null) {
                        if (idUnfollow.followers.remove((Integer) meuIdUnfollow)) {
                            System.out.println("Você parou de seguir " + idUnfollow.nome);
                        } else {
                            System.out.println("Você nem seguia essa pessoa!!");
                        }
                        System.out.println("Total de seguidores atual de " + idUnfollow.nome);
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }
                    break;

                case 6:
                    System.out.print("Digite o SEU ID: ");
                    int meuIdVer = sc.nextInt();
                    System.out.print("Digite o ID da pessoa que quer ver os seguidores: ");
                    int verFollowersId = sc.nextInt();

                    User.Conta verFollowers = idSearch.buscarPorId(usersCadastrados, verFollowersId);

                    if (verFollowers != null) {
                        System.out.println("Seguidores de " + verFollowers.nome + ":");

                        if (verFollowers.getSeguidoresQuantity().isEmpty()) {
                            System.out.println("Essa conta ainda não possui seguidores.");
                        } else {

                            ArrayList<Integer> followers = verFollowers.getSeguidoresQuantity();

                            for (int seguidor : followers) {
                                System.out.println("- " + followers.size());
                            }
                        }

                    } else {
                        System.out.println("Erro Conta com ID " + verFollowersId + " não encontrada");
                    }
                    break;

                case 7:
                    System.out.println("Saindo... ");
                    break;

                default:
                    System.out.println("Opção em construção!");

            }
        }
    }
}