package entities;
import java.util.PriorityQueue;

public class FilaPaciente {
    private PriorityQueue<Paciente> fila = new PriorityQueue<>(
            (p1, p2) -> Integer.compare(p2.getGrauRisco(), p1.getGrauRisco())
    );

    public void adicionarPaciente(Paciente p) {
        fila.add(p);
        System.out.println("Paciente " + p.getNome() + " adicionado à fila.");
    }

    public void atenderPaciente() {
        if (!fila.isEmpty()) {
            System.out.println("Atendendo: " + fila.poll().getNome());
        } else {
            System.out.println("Fila vazia.");
        }
    }


    public void exibirFila() {
        fila.forEach(System.out::println);
    }
}