package org.cuatrovientos.dam.psp.TaquillasCine;

public class Cliente {

    private int numeroCliente;

    public Cliente(int numeroCliente) {
        this.numeroCliente = numeroCliente;
    }

    public int getNumeroCliente() {
        return numeroCliente;
    }

    @Override
    public String toString() {
        return "Cliente [numeroCliente=" + numeroCliente + "]";
    }
}

