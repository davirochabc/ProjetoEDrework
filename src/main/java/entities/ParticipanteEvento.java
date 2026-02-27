package entities;

public class ParticipanteEvento {
    private String nome;
    private int inscricao;
    private String eventoNome;
    private int vip;

    public ParticipanteEvento(String nome, int inscricao, String eventoNome, int vip) {
        this.nome = nome;
        this.inscricao = inscricao;
        this.eventoNome = eventoNome;
        this.vip = vip;
    }

    public String getNome() { return nome; }
    public int getInscricao() { return inscricao; }
    public int getVip() { return vip; }
}