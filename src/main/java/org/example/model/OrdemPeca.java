package org.example.model;

public class OrdemPeca {
    private int idOrdem;
    private int idPeca;
    private double quantidade;

    public OrdemPeca(){

    }
    public OrdemPeca(int idOrdem, int idPeca, double quantidade) {
        this.idOrdem = idOrdem;
        this.idPeca = idPeca;
        this.quantidade = quantidade;
    }

    public OrdemPeca(int idPeca, double quantidade) {
        this.idPeca = idPeca;
        this.quantidade = quantidade;
    }

    public int getIdOrdem() {
        return idOrdem;
    }

    public void setIdOrdem(int id) {
        this.idOrdem = id;
    }

    public int getIdPeca() {
        return idPeca;
    }

    public void setIdPeca(int idPeca) {
        this.idPeca = idPeca;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }
}