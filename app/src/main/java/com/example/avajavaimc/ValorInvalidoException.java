package com.example.avajavaimc;

// ======================================================
// EXCEÇÃO PERSONALIZADA
// ======================================================
// Em Kotlin seria:
// class ValorInvalidoException : Exception()
//
// Responsável por validar peso e altura.
//
// Conceitos:
// - Exceções
// - Tratamento de Erros
// ======================================================

class ValorInvalidoException extends Exception {

    public ValorInvalidoException(String mensagem) {

        super(mensagem);
    }
}
