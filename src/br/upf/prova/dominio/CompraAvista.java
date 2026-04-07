package br.upf.prova.dominio;

import java.util.Date;
import java.util.List;

public class CompraAvista extends Compra {
    private String tipoPagamento;

    public CompraAvista(Integer id, List<CompraItem> listaCompraItem, Double valorTotal, Date data, String tipoPagamento) {
        super(id, listaCompraItem, valorTotal, data);
        this.tipoPagamento = tipoPagamento;
    }

    public CompraAvista (){

    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    @Override
    public String toString() {
        return "CompraAvista{" +
                "tipoPagamento='" + tipoPagamento + '\'' +
                "} " + super.toString();
    }
}
