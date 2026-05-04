package br.com.fiap.EnzoGrisolia555706.Controller;

import br.com.fiap.EnzoGrisolia555706.Model.Bebida;
import br.com.fiap.EnzoGrisolia555706.Repository.BebidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bebidas")
public class BebidaController {

    @Autowired
    private BebidaRepository bebidaRepository;

    @GetMapping
    public List<Bebida> findAll() {
        return bebidaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bebida> findById(@PathVariable Long id) {
        Optional<Bebida> bebida = bebidaRepository.findById(id);
        return bebida.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Bebida create(@RequestBody Bebida bebida) {
        return bebidaRepository.save(bebida);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bebida> update(@PathVariable Long id, @RequestBody Bebida bebidaAtualizada) {
        Optional<Bebida> bebidaExistente = bebidaRepository.findById(id);
        if (bebidaExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Bebida bebida = bebidaExistente.get();
        bebida.setNome(bebidaAtualizada.getNome());
        bebida.setPreco(bebidaAtualizada.getPreco());
        bebida.setTipo(bebidaAtualizada.getTipo());
        bebida.setVolumeMl(bebidaAtualizada.getVolumeMl());
        bebida.setAlcoolica(bebidaAtualizada.getAlcoolica());
        return ResponseEntity.ok(bebidaRepository.save(bebida));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!bebidaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        bebidaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
