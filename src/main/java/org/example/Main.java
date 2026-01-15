package org.example;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        int escolha_cat = 0;
        int escolha;
        String nome = "";
        double preco = 0;

        do {
            System.out.println("""
                    \s
                    SISTEMA DE CATÁLOGO DE PRODUTOS
                    ===============================
                    Qual categoria de produtos vocẽ deseja acessar
                    \s
                    1. Alimentos\s
                    2. Bebidas\s
                    3. Beleza\s
                    4. Novo produto\s
                    5. Sair do programa\s
                    """);

            escolha = scanner.nextInt();
            scanner.nextLine();
            limparConsole();

            switch (escolha) {

                case 1:
                    System.out.println("====ALIMENTOS====");
                    GerenciarArquivos.LerArquivos("alimentos.txt");
                    voltarMenu(scanner);
                    break;
                case 2:
                    System.out.println("====BEBIDAS====");
                    GerenciarArquivos.LerArquivos("bebidas.txt");
                    voltarMenu(scanner);
                    break;
                case 3:
                    System.out.println("====PRODUTOS DE BELEZA====");
                    GerenciarArquivos.LerArquivos("produtos_beleza.txt");
                    voltarMenu(scanner);
                    break;
                case 4:
                    preco = 0;
                    escolha_cat = 0;
                    nome = "";

                    while (preco == 0) {
                        try {
                                System.out.println("SISTEMA DE CRIAÇÃO DE PRODUTOS");
                                System.out.println("==============================");

                                System.out.println("Digite o nome do produto");
                                nome = scanner.nextLine();

                                System.out.println("Digite o preço do produto");
                                preco = scanner.nextDouble();
                                scanner.nextLine();

                                System.out.println("Escolha a categoria do produto");
                                System.out.println("""
                                        \s
                                        1. Alimento\s
                                        2. Bebida\s
                                        3. Produtos de Beleza\s
                                        \s""");
                        }catch (InputMismatchException e) {
                            System.out.println("O campo não pode conter letras, apenas números! " + e.getMessage());
                            scanner.nextLine();
                            preco = 0;}}

                    String categoria = "";

                    while (escolha_cat == 0) {
                        try {
                            escolha_cat = scanner.nextInt();
                            scanner.nextLine();
                            limparConsole();

                            if (escolha_cat == 1) {
                                categoria = "Alimento";
                            } else if (escolha_cat == 2) {
                                categoria = "Bebida";
                            } else if (escolha_cat == 3) {
                                categoria = "Produtos de Beleza";
                            }

                            Produtos produtos = new Produtos(nome, preco, categoria);
                            List<Produtos> lista_prod = new ArrayList<>();

                            lista_prod.add(produtos);
                            if (escolha_cat == 1) {
                                GerenciarArquivos.SalvarArquivos("alimentos.txt", produtos);
                            } else if (escolha_cat == 2) {
                                GerenciarArquivos.SalvarArquivos("bebidas.txt", produtos);
                            } else if (escolha_cat == 3) {
                                GerenciarArquivos.SalvarArquivos("produtos_beleza.txt", produtos);
                            } else {
                                System.out.println("Escolha apenas uma das opções disponíveis");
                                escolha_cat = 0;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("O campo não pode conter letras, apenas números! " + e.getMessage());}
                    }    break;
            }
        }while (escolha != 5) ;
    }
        public static void limparConsole() {
            try {
                if (System.getProperty("os.name").contains("Windows")) {
                    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                } else {
                    new ProcessBuilder("clear").inheritIO().start().waitFor();
                }
            } catch (Exception e) {
                for (int i = 0; i < 50; i++) System.out.println();
            }
        }

        public static void voltarMenu(Scanner scanner) {
            System.out.println("\n------------------------------------");
            System.out.println("Digite qualquer tecla para voltar ao menu principal");
            scanner.nextInt();
            limparConsole();
        }
    }

