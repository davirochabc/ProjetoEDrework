package entities;
import java.util.Date;

public class Paciente {
    private String nome;
    private String historico;
    private int idade;
    private Date ultimaConsulta;
    private int grauRisco;

    public Paciente(String nome, String historico, int idade, Date ultimaConsulta, int grauRisco) {
        this.nome = nome;
        this.historico = historico;
        this.idade = idade;
        this.ultimaConsulta = ultimaConsulta;
        this.grauRisco = grauRisco;
    }

    public String getNome() { return nome; }
    public void setHistorico(String historico) { this.historico = historico; }
    public int getGrauRisco() { return grauRisco; }
    @Override public String toString() { return nome + " (Risco: " + grauRisco + ")"; }
}