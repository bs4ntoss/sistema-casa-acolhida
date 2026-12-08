package br.com.casaacolhida.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "residente_id", nullable = false)
    @NotNull(message = "Selecione um residente.")
    private Residente residente;

    @NotBlank(message = "O nome do medicamento é obrigatório.")
    @Size(max = 120)
    private String nome;

    @NotBlank(message = "A dosagem é obrigatória.")
    @Size(max = 100)
    private String dosagem;

    @NotBlank(message = "O horário é obrigatório.")
    @Size(max = 100)
    private String horario;

    @Size(max = 500)
    private String observacoes;

    public Medicamento() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Residente getResidente() {
        return residente;
    }

    public void setResidente(Residente residente) {
        this.residente = residente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}