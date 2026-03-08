package com.clark.padroes.projeto.spring.exception;

public class CepInvalidoException extends RuntimeException {

    public CepInvalidoException(String cep) {
        super("CEP inválido ou não encontrado: " + cep);
    }
}