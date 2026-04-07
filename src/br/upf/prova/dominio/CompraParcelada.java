package br.upf.prova.dominio;

import java.util.Date;
import java.util.List;

public class CompraParcelada extends Compra {
    private Integer numParcelas;
    private Double valorParcelas;

    public CompraParcelada(Integer id, List<CompraItem> listaCompraItem, Double valorTotal, Date data, Integer numParcelas, Double valorParcelas) {
        super(id, listaCompraItem, valorTotal, data);
        this.numParcelas = numParcelas;
        this.valorParcelas = valorParcelas;
    }

    public CompraParcelada(){

    }

    public Integer getNumParcelas() {
        return numParcelas;
    }

    public void setNumParcelas(Integer numParcelas) {
        this.numParcelas = numParcelas;
    }

    public Double getValorParcelas() {
        return valorParcelas;
    }

    public void setValorParcelas(Double valorParcelas) {
        this.valorParcelas = valorParcelas;
    }

    @Override
    public String toString() {
        return "CompraParcelada{" +
                "numParcelas=" + numParcelas +
                ", valorParcelas=" + valorParcelas +
                "} " + super.toString();
    }
}
