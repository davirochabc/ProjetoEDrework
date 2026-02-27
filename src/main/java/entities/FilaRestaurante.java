package entities;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class FilaRestaurante {
    private Queue<Pedido> filaPreparo = new LinkedList<>();
    private Stack<Pedido> historicoPedidos = new Stack<>();

    public void adicionarPedido(Pedido p) {
        filaPreparo.add(p);
        historicoPedidos.push(p);
    }

    public Pedido desfazerUltimaOperacao() {
        if (!historicoPedidos.isEmpty()) {
            Pedido desfeito = historicoPedidos.pop();
            filaPreparo.remove(desfeito);
            System.out.println("Pedido '" + desfeito.getNome() + "' cancelado.");
            return desfeito;

        } else {
            System.out.println("Nenhum pedido para desfazer.");
            return null;
        }
    }

    public void processarPedido() {
        if (!filaPreparo.isEmpty()) {
            System.out.println("Processando: " + filaPreparo.poll().getNome());
        } else {
            System.out.println("Cozinha sem pedidos no momento.");
        }
    }
}