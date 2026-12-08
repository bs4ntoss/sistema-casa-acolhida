package br.com.casaacolhida.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class RegistroCuidado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "residente_id", nullable = false)
    @NotNull(message = "Selecione um residente.")
    private Residente residente;

       @NotBlank(message = "Informe o tipo de cuidado.")
    @Size(max = 120)
    @Pattern(
        regexp = "^(Banho|Alimentação|Higiene pessoal|Troca de roupa de cama|Limpeza do quarto|Acompanhamento de saúde|Outros)$",
        message = "Selecione um tipo de cuidado válido."
    )
    private String tipoCuidado;

    @NotNull(message = "Informe a data do cuidado.")
    @PastOrPresent(message = "A data não pode ser futura.")
    private LocalDate data;

    @NotNull(message = "Informe o horário do cuidado.")
    private LocalTime horario;

    @Size(max = 500)
    private String observacoes;

    public RegistroCuidado() {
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

    public String getTipoCuidado() {
        return tipoCuidado;
    }

    public void setTipoCuidado(String tipoCuidado) {
        this.tipoCuidado = tipoCuidado;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}