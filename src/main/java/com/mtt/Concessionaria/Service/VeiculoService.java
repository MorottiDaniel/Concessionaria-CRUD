package com.mtt.Concessionaria.Service;

import com.mtt.Concessionaria.Entity.VeiculosEntity;
import com.mtt.Concessionaria.Repositoy.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {
    @Autowired
    private VeiculoRepository veiculoRepository;

    public VeiculosEntity criarVeiculo(VeiculosEntity entity){
        return veiculoRepository.save(entity);
    }

    public List<VeiculosEntity> findAll(){
        return veiculoRepository.findAll();
    }

    public VeiculosEntity buscarPorId(Long id){
        return veiculoRepository.findById(id).get();
    }

    public VeiculosEntity putVeiculo(VeiculosEntity entity, Long id){
        VeiculosEntity veiculosEntity = veiculoRepository.findById(id).get();
        veiculosEntity.setModelo(entity.getModelo());
        veiculosEntity.setPlaca(entity.getPlaca());
        veiculosEntity.setValorDiaria(entity.getValorDiaria());
        veiculosEntity.setCombustivel(entity.getCombustivel());
        return veiculoRepository.save(veiculosEntity);
    }

    public void delete(Long id){
        veiculoRepository.deleteById(id);
    }
}
