public class App {
    public static void main(String[] args) throws Exception {
        
        Pedido pedido01 = new Pedido("Joao", 5000);

        Expedicao expedicao01 = new Expedicao(pedido01, "AV lalala");

        expedicao01.enviarPedido();
        expedicao01.gerarNotaFiscal();




    }
}
