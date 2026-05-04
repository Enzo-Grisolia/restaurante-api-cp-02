package br.com.fiap.EnzoGrisolia555706.Controller;

import br.com.fiap.EnzoGrisolia555706.Model.Prato;
import br.com.fiap.EnzoGrisolia555706.Repository.PratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pratos")
public class PratoController {

    @Autowired
    private PratoRepository pratoRepository;

    @GetMapping
    public List<Prato> findAll() {
        return pratoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prato> findById(@PathVariable Long id) {
        Optional<Prato> prato = pratoRepository.findById(id);
        return prato.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Prato create(@RequestBody Prato prato) {
        return pratoRepository.save(prato);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prato> update(@PathVariable Long id, @RequestBody Prato pratoAtualizado) {
        Optional<Prato> pratoExistente = pratoRepository.findById(id);
        if (pratoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Prato prato = pratoExistente.get();
        prato.setNome(pratoAtualizado.getNome());
        prato.setPreco(pratoAtualizado.getPreco());
        prato.setCategoria(pratoAtualizado.getCategoria());
        prato.setDescricao(pratoAtualizado.getDescricao());
        prato.setDisponivel(pratoAtualizado.getDisponivel());
        return ResponseEntity.ok(pratoRepository.save(prato));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!pratoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pratoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
