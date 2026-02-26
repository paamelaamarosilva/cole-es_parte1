package br.com.amaro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SepararPorSexo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> pessoas = new ArrayList<>();
        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        System.out.println("Digite nome e sexo separados por virgula (ex: Ana, F)");
        System.out.println("Digite 'sair' para finalizar");

        while(true) {
            String entrada = scanner.nextLine();

            if(entrada.equalsIgnoreCase("sair")){
                break;
            }

            pessoas.add(entrada);
        }

        for (String pessoa : pessoas) {

            String[] dados = pessoa.split(",");

            String nome = dados[0];
            String sexo = dados[1];

            if (sexo.equalsIgnoreCase("M")) {
                masculino.add(nome);
            } else if (sexo.equalsIgnoreCase("F")) {
                feminino.add(nome);
            }
        }

        System.out.println("Grupo Masculino: " + masculino);
        System.out.println("Grupo Feminino: " + feminino);

        scanner.close();
    }

    }
