package br.upf.prova.programas;

import br.upf.prova.dominio.Compra;
import br.upf.prova.dominio.CompraAvista;
import br.upf.prova.dominio.CompraItem;
import br.upf.prova.dominio.Produto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    static ArrayList<Produto> listaProdutos = new ArrayList<>();
    static ArrayList<Compra> listaCompras = new ArrayList<>();
    public static void main (String[] args){

        Produto p1 = new Produto(1,"Capinha",50.00);
        Produto p2 = new Produto(2,"Carregador",80.00);
        listaProdutos.add(p1);
        listaProdutos.add(p2);

        CompraAvista avista = new CompraAvista();
        avista.setId(1);
        avista.setData(new Date());
        avista.setTipoPagamento("PIX");
        listaCompras.add(avista);


        List<CompraItem> itens = new ArrayList<>();
        CompraItem item1 = new CompraItem(1,2.0,p1);
        CompraItem item2 = new CompraItem(2,1.0,p2);

        itens.add(item1);
        itens.add(item2);

        avista.setListaCompraItem(itens);
        avista.CalcularValorTotal();

        System.out.println(listaCompras);


        System.out.println("Valor Total da Compra: " + avista.getValorTotal());





    }

    }

