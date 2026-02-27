package entities;

import java.util.ArrayList;
import java.util.List;

public class Mesa {
    private int numero;
    private String cliente;
    private boolean status;
    private List<Pedido> pedidos = new ArrayList<>();

    public Mesa(int numero, String cliente, boolean status) {
        this.numero = numero;
        this.cliente = cliente;
        this.status = status;
    }
    public int getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public void addPedido(Pedido p) { pedidos.add(p); }
    public void removerPedido(Pedido p) {
        pedidos.remove(p);
    }
    public double getTotalPedido() { return pedidos.stream().mapToDouble(Pedido::getPreco).sum(); }

@Override
public String toString() {
    return "Mesa #" + numero + " | Cliente: " + cliente + " | Total da conta: R$" + getTotalPedido();
}
    }