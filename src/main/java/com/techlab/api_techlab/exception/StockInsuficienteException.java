package com.techlab.api_techlab.exception;

//Uso RuntimeException(UNCHECKED) para no capturarla con try/catch
public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException (String mensaje) {
        super(mensaje);
    } 
}