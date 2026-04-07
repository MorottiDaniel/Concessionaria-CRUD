package com.mtt.Concessionaria.Controller;

import com.mtt.Concessionaria.Entity.VeiculosEntity;
import com.mtt.Concessionaria.Service.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/veiculos")
public class VeiculoController {
    @Autowired
    private VeiculoService veiculoService;

    @PostMapping
    public ResponseEntity<VeiculosEntity> criarVeiculo(@RequestBody VeiculosEntity entity){
        VeiculosEntity veiculo = veiculoService.criarVeiculo(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}")
                .buildAndExpand(veiculo.getId()).toUri();
        return ResponseEntity.created(uri).body(veiculo);
    }

    @GetMapping
    public ResponseEntity<List<VeiculosEntity>> findAll(){
        List<VeiculosEntity> entities = veiculoService.findAll();
        return ResponseEntity.ok().body(entities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeiculosEntity> buscarPorid(@PathVariable Long id){
        try {
            VeiculosEntity entity = veiculoService.buscarPorId(id);
            return ResponseEntity.ok().body(entity);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<VeiculosEntity> putVeiculo(@RequestBody VeiculosEntity entity,
                                                     @PathVariable Long id){
        try {
            VeiculosEntity veiculo = veiculoService.putVeiculo(entity, id);
            return ResponseEntity.ok().body(veiculo);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        try {
            veiculoService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}
