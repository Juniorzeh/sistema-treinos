package br.com.jose.treinos.sistema_treinos.service.impl;

import br.com.jose.treinos.sistema_treinos.entity.Treino;
import br.com.jose.treinos.sistema_treinos.exception.NotFoundException;
import br.com.jose.treinos.sistema_treinos.repository.TreinoRepository;
import br.com.jose.treinos.sistema_treinos.service.TreinoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreinoServiceImpl implements TreinoService {

    private final TreinoRepository repository;

    public TreinoServiceImpl(TreinoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Treino> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Treino buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Treino id=" + id + " nao encontrado"));
    }

    @Override
    public Treino salvar(Treino treino) {
        return repository.save(treino);
    }

    @Override
    public Treino atualizar(Long id, Treino treino) {
        Treino existente = buscarPorId(id);

        existente.setNome(treino.getNome());
        existente.setDescricao(treino.getDescricao());
        existente.setNivel(treino.getNivel());

        return repository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Treino id=" + id + " nao encontrado");
        }
        repository.deleteById(id);
    }
}
