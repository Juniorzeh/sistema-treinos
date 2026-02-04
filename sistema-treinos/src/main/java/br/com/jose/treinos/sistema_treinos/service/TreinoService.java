package br.com.jose.treinos.sistema_treinos.service;

import br.com.jose.treinos.sistema_treinos.entity.Treino;

import java.util.List;

public interface TreinoService {
    List<Treino> listarTodos();
    Treino buscarPorId(Long id);
    Treino salvar(Treino treino);
    Treino atualizar(Long id, Treino treino);
    void deletar(Long id);
}
