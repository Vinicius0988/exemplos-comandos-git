public class Expedicao {
         
    Pedido pedido;
    String endereco;

     public Expedicao(Pedido pedido, String endereco) {
        this.pedido = pedido;
        this.endereco = endereco;
    }

    public Pedido getPedido() {
        return pedido;
    }

     public void setPedido(Pedido pedido) {
         this.pedido = pedido;
     }

     public String getEndereco() {
         return endereco;
     }

     public void setEndereco(String endereco) {
         this.endereco = endereco;
     }

    // Baixa coesão: Método para envio do pedido
    public void enviarPedido() {
        System.out.println("Pedido enviado para: " + endereco);
    }

    // Baixa coesão: Método para gerar nota fiscal
    public void gerarNotaFiscal() {
        String nomeCliente  = this.pedido.getCliente();
        System.out.println("Nota fiscal gerada para o cliente " + nomeCliente);
    }


}
