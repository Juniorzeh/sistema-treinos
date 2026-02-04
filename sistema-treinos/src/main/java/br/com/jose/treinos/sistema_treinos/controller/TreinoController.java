package br.com.jose.treinos.sistema_treinos.controller;

import br.com.jose.treinos.sistema_treinos.entity.Treino;
import br.com.jose.treinos.sistema_treinos.service.TreinoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos")
@CrossOrigin("*")
public class TreinoController {

    private final TreinoService service;

    public TreinoController(TreinoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Treino> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Treino buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Treino criar(@RequestBody Treino treino) {
        return service.salvar(treino);
    }

    @PutMapping("/{id}")
    public Treino atualizar(@PathVariable Long id, @RequestBody Treino treino) {
        return service.atualizar(id, treino);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
