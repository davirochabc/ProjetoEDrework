package entities;
import java.util.LinkedList;

public class Restaurante {
    private LinkedList<Mesa> mesasAtivas = new LinkedList<>();

    public void addMesa(Mesa m) { mesasAtivas.add(m); }

    public Mesa buscarMesa(int numero) {
        return mesasAtivas.stream().filter(m -> m.getNumero() == numero).findFirst().orElse(null);
    }

    public void limparMesa(int numero) {
        mesasAtivas.removeIf(m -> m.getNumero() == numero);
    }
    public double fecharContaMesa(int numeroMesa, Medico medico) {
        Mesa mesa = buscarMesa(numeroMesa);

        if (mesa == null) {
            return -1.0;
        }

        double total = mesa.getTotalPedido();

        if (medico != null) {
            total = total * 0.90;
        }

        limparMesa(numeroMesa);

        return total;
    }
}