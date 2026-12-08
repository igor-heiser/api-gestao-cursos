package br.com.api_gestao_cursos.repository;

import br.com.api_gestao_cursos.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Responsável pelas operações de persistência do professor.
 */
@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}