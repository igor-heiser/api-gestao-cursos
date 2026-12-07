package br.com.api_gestao_cursos.repository;

import br.com.api_gestao_cursos.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository  extends JpaRepository<Curso, Long> {
}