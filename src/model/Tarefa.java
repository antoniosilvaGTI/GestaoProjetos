package model;

import java.sql.Date;

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private int projetoId;
    private int responsavelId;
    private String status; // "pendente", "em execução", "concluída"
    private Date dataInicioPrevista;
    private Date dataFimPrevista;
    private Date dataInicioReal;
    private Date dataFimReal;

    public Tarefa() {}

    public Tarefa(int id, String titulo, String descricao, int projetoId, int responsavelId, String status,
                  Date dataInicioPrevista, Date dataFimPrevista, Date dataInicioReal, Date dataFimReal) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.projetoId = projetoId;
        this.responsavelId = responsavelId;
        this.status = status;
        this.dataInicioPrevista = dataInicioPrevista;
        this.dataFimPrevista = dataFimPrevista;
        this.dataInicioReal = dataInicioReal;
        this.dataFimReal = dataFimReal;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public int getProjetoId() { return projetoId; }
    public void setProjetoId(int projetoId) { this.projetoId = projetoId; }
    public int getResponsavelId() { return responsavelId; }
    public void setResponsavelId(int responsavelId) { this.responsavelId = responsavelId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getDataInicioPrevista() { return dataInicioPrevista; }
    public void setDataInicioPrevista(Date dataInicioPrevista) { this.dataInicioPrevista = dataInicioPrevista; }
    public Date getDataFimPrevista() { return dataFimPrevista; }
    public void setDataFimPrevista(Date dataFimPrevista) { this.dataFimPrevista = dataFimPrevista; }
    public Date getDataInicioReal() { return dataInicioReal; }
    public void setDataInicioReal(Date dataInicioReal) { this.dataInicioReal = dataInicioReal; }
    public Date getDataFimReal() { return dataFimReal; }
    public void setDataFimReal(Date dataFimReal) { this.dataFimReal = dataFimReal; }
}
