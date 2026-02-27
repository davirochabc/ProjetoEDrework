package entities;

public class Medico {
    private String nome;
    private String especialidade;
    private boolean disponivel;
    private int crm;

    public Medico(String nome, String especialidade, boolean disponivel, int crm) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.disponivel = disponivel;
        this.crm = crm;
    }

    public String getNome() { return nome; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    public int getCrm() { return crm; }

    public void incrementarConsultas() { }
    @Override public String toString() { return "Dr(a). " + nome + " | CRM: " + crm + " | " + especialidade; }
}

