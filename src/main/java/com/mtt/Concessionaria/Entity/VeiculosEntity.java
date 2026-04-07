package com.mtt.Concessionaria.Entity;

import com.mtt.Concessionaria.ENUM.TipoCombustivel;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity (name = "Veiculo")
@Table (name = "TB_fronta")
public class VeiculosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modelo;
    private String placa;
    private BigDecimal valorDiaria;

    @Enumerated(EnumType.STRING)
    private TipoCombustivel combustivel;

    public VeiculosEntity() {
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public BigDecimal getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(BigDecimal valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public TipoCombustivel getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(TipoCombustivel combustivel) {
        this.combustivel = combustivel;
    }
}
