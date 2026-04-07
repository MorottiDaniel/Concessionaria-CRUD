package com.mtt.Concessionaria.ENUM;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoCombustivel {
    GASOLINA(0), ETANOL(1), DIESEL(2), FLEX(3), ELETRICO(4);

    private final int valor;

    TipoCombustivel(int valor) {
        this.valor = valor;
    }

    @JsonCreator
    public static TipoCombustivel fromValue(int value){
        for(TipoCombustivel tipo: TipoCombustivel.values()){
            if(tipo.valor == value){
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de combustivel invalido: "+ value);
    }

    @JsonValue
    public String toValue(){
        return this.name();
    }
}
