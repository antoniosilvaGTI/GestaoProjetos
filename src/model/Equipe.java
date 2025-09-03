package model;

import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private String descricao;
    private List<Integer> membrosIds; // Lista de IDs de usuários

    public Equipe() {}

    public Equipe(int id, String nome, String descricao, List<Integer> membrosIds) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.membrosIds = membrosIds;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Integer> getMembrosIds() { return membrosIds; }
    public void setMembrosIds(List<Integer> membrosIds) { this.membrosIds = membrosIds; }
}