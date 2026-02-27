package entities;
import java.util.Date;

public class Evento {
    private String nome;
    private Date data;
    private String local;
    private int capacidade;

    public Evento(String nome, Date data, String local, int capacidade) {
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.capacidade = capacidade;
    }

    public String getNome() { return nome; }
    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }
}