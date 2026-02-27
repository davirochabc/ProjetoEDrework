package entities;

public class Pedido {
    private String nome;
    private int tempo;
    private int quantidade;
    private double preco;
    private boolean isMedico;
    private int mesa;

    public Pedido(String nome, int tempo, int quantidade, double preco, int mesa) {
        this.nome = nome;
        this.tempo = tempo;
        this.quantidade = quantidade;
        this.preco = preco;
        this.mesa = mesa;
    }
    public void setIsMedico(boolean isMedico) { this.isMedico = isMedico; }
    public double getPreco() { return preco * quantidade; }
    public String getNome() { return nome; }
    public int getMesa(){return mesa;}

@Override
public String toString() {
    return quantidade + "x " + nome + " (R$" + getPreco() + ")";
}
    }