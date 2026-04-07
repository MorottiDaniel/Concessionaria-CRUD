package com.mtt.Concessionaria.Repositoy;

import com.mtt.Concessionaria.Entity.VeiculosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeiculoRepository extends JpaRepository<VeiculosEntity, Long> {
}
