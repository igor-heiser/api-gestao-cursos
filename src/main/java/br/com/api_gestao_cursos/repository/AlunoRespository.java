package br.com.api_gestao_cursos.repository;

import br.com.api_gestao_cursos.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRespository  extends JpaRepository<Aluno, Long> {
}