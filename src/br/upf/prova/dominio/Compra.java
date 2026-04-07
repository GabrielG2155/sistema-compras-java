    package br.upf.prova.dominio;

    import java.util.Date;
    import java.util.List;

    public class Compra {
        private Integer id;
        private Date data;
        private Double valorTotal;
        private List<CompraItem> listaCompraItem;

        public Compra(Integer id, List<CompraItem> listaCompraItem, Double valorTotal, Date data) {
            this.id = id;
            this.listaCompraItem = listaCompraItem;
            this.valorTotal = valorTotal;
            this.data = data;
        }
        public Compra(){

        }

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Date getData() {
            return data;
        }

        public void setData(Date data) {
            this.data = data;
        }

        public Double getValorTotal() {
            return valorTotal;
        }

        public void setValorTotal(Double valorTotal) {
            this.valorTotal = valorTotal;
        }

        public List<CompraItem> getListaCompraItem() {
            return listaCompraItem;
        }

        public void setListaCompraItem(List<CompraItem> listaCompraItem) {
            this.listaCompraItem = listaCompraItem;
        }

        public void CalcularValorTotal (){
            valorTotal = 0.0;
            for (CompraItem item : listaCompraItem){
                valorTotal += item.getQuantidade() * item.getProduto().getPreco();

            }


        }

        @Override
        public String toString() {
            return "Compra{" +
                    "id=" + id +
                    ", data=" + data +
                    ", valorTotal=" + valorTotal +
                    ", listaCompraItem=" + listaCompraItem +
                    '}';
        }
    }
