package com.br.elovital_backend.exception;

public class CredenciaisInvalidas extends RuntimeException {
    public CredenciaisInvalidas(String mensagem) {
        super(mensagem);
    }
}
