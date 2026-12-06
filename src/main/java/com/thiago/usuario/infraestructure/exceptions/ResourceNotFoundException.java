package com.thiago.usuario.infraestructure.exceptions;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException (String mensagem){
        super(mensagem);
    }

    public ResourceNotFoundException (String mensage, Throwable throwable){
        super(mensage,throwable);
    }
}
