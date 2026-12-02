package com.techlab.api_techlab.exception;

//Uso RuntimeException(UNCHECKED) para no capturarla con try/catch
public class ProductoNoEncontradoException extends RuntimeException{
    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}