package com.example.avajavaimc;

// ======================================================
// CLASSE CalculadoraIMC
// ======================================================
// Em Kotlin seria:
// class CalculadoraIMC
//
// Em Android moderno poderia ser:
// - Repository
// - Service
//
// Responsável por calcular e classificar o IMC.
//
// Conceitos:
// - Implementação de Interface
// - Polimorfismo
// ======================================================

class CalculadoraIMC implements IMCInterface {

    private final Pessoa pessoa;

    // Construtor
    public CalculadoraIMC(Pessoa pessoa) {

        this.pessoa = pessoa;
    }

    // Polimorfismo
    @Override
    public double calcularIMC() {

        return pessoa.getPeso() /
                (pessoa.getAltura() * pessoa.getAltura());
    }

    // Polimorfismo
    @Override
    public String classificarIMC() {

        double imc = calcularIMC();

        // Controle de Fluxo
        if (imc < 18.5) {

            return "Abaixo do peso";

        } else if (imc < 25) {

            return "Peso normal";

        } else if (imc < 30) {

            return "Sobrepeso";

        } else {

            return "Obesidade";
        }
    }
}