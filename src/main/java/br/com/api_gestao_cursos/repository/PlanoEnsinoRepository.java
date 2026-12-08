package br.com.api_gestao_cursos.repository;

import br.com.api_gestao_cursos.entity.PlanoEnsino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Responsável pelas operações de persistência do plano de ensino.
 */
@Repository
public interface PlanoEnsinoRepository  extends JpaRepository<PlanoEnsino, Long> {
}