package org.example;

import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedReader;


public class GerenciarArquivos {


    public static void SalvarArquivos(String nomeArquivo, Produtos produto) {
        try (
                FileWriter fw = new FileWriter(nomeArquivo, true);
                PrintWriter pw = new PrintWriter(fw)) {
            pw.println(produto);
            System.out.println("Produto salvo com sucesso");

        } catch (IOException e) {
            System.err.println("Ocorreu um erro ao salvar o produto no catálogo" + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void LerArquivos(String nomeArquivo) {
        try {
            FileReader arq = new FileReader(nomeArquivo);
            BufferedReader lerArq = new BufferedReader(arq);

            String linha = lerArq.readLine();

            while (linha != null) {
                System.out.println(linha);

                linha = lerArq.readLine();
            }
        }  catch (IOException e){
            System.err.println("Erro ao exibir o catálogo");
            e.getMessage();
        }
    }
}
