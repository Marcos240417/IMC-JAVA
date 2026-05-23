package com.example.avajavaimc;

// ======================================================
// CLASSE PRINCIPAL SistemaIMC
// ======================================================
// Em Kotlin seria:
// object SistemaIMC
//
// Ou:
// fun main()
//
// Em Android moderno poderia ser:
// - ViewModel
// - Controller
//
// Responsável pelo fluxo principal.
//
// Conceitos:
// - ArrayList
// - Estrutura de Repetição
// - Entrada de Dados
// ======================================================

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaIMC {

    public static void main(String[] args) {

        // ==================================================
        // ARRAYLIST
        // ==================================================
        // Em Kotlin seria:
        // mutableListOf<Pessoa>()
        //
        // Responsável por armazenar pessoas.
        // ==================================================

        try (Scanner scanner = new Scanner(System.in)) {
            ArrayList<Pessoa> pessoas = new ArrayList<>();
            System.out.println("===== SISTEMA DE IMC =====");

            // Entrada de dados
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o peso: ");
            double peso = scanner.nextDouble();

            System.out.print("Digite a altura: ");
            double altura = scanner.nextDouble();

            // Tratamento de exceção
            if (peso <= 0 || altura <= 0) {

                throw new ValorInvalidoException(
                        "Peso e altura devem ser maiores que zero."
                );
            }

            // Criando objeto
            Pessoa pessoa = new Pessoa(
                    nome,
                    peso,
                    altura
            );

            // Adicionando no ArrayList
            pessoas.add(pessoa);

            // Estrutura de repetição
            for (Pessoa p : pessoas) {

                // Objeto calculadora
                CalculadoraIMC calculadora =
                        new CalculadoraIMC(p);

                System.out.println("\n===== RESULTADO =====");

                System.out.println(
                        "Nome: " + p.getNome()
                );

                System.out.printf(
                        "IMC: %.2f\n",
                        calculadora.calcularIMC()
                );

                System.out.println(
                        "Classificação: "
                                + calculadora.classificarIMC()
                );
            }

        } catch (ValorInvalidoException e) {

            System.out.println(
                    "Erro: " + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Erro inesperado!"
            );

        }
    }
}
