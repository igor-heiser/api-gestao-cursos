package br.com.api_gestao_cursos.dto.curso;

import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;

import java.util.Set;

public record CursoResponseDTO(
        Long id,
        String nome,
        Integer cargaHoraria,
        ProfessorResponseDTO professor,
        PlanoEnsinoResponseDTO planoEnsino,
        Set<AlunoResponseDTO> alunos
) {
}