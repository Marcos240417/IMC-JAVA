package com.example.avajavaimc;

// ======================================================
// ======================================================
// CLASSE Pessoa
// ======================================================
// Em Kotlin seria:
// data class Pessoa
//
// Em Android moderno poderia ser:
// - Model
// - Entity
//
// Responsável pelos dados da pessoa.
//
// Conceitos:
// - Encapsulamento
// - Objetos
// ======================================================

class Pessoa {

    // Encapsulamento
    private final String nome;
    private final double peso;
    private final double altura;

    // Construtor
    public Pessoa(String nome, double peso, double altura) {

        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }
}
