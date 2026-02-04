package br.com.jose.treinos.sistema_treinos.repository;

import br.com.jose.treinos.sistema_treinos.entity.Treino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TreinoRepository extends JpaRepository<Treino, Long> {
}
