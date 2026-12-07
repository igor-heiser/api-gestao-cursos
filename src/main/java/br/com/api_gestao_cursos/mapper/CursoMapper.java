package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.curso.CursoRequestDTO;
import br.com.api_gestao_cursos.dto.curso.CursoResponseDTO;
import br.com.api_gestao_cursos.entity.Curso;
import br.com.api_gestao_cursos.entity.PlanoEnsino;
import br.com.api_gestao_cursos.entity.Professor;

import java.util.List;

public class CursoMapper {

    public static Curso toEntity(CursoRequestDTO requestDTO, Professor professor, PlanoEnsino planoEnsino) {
        return Curso.builder()
                .nome(requestDTO.nome())
                .cargaHoraria(requestDTO.cargaHoraria())
                .professor(professor)
                .planoEnsino(planoEnsino)
                .build();
    }

    public static CursoResponseDTO toResponse(Curso curso) {
        return new CursoResponseDTO(
                curso.getId(),
                curso.getNome(),
                curso.getCargaHoraria(),
                ProfessorMapper.toResponse(curso.getProfessor()),
                PlanoEnsinoMapper.toResponse(curso.getPlanoEnsino()),
                AlunoMapper.toSetResponse(curso.getAlunos())
        );
    }

    public static List<CursoResponseDTO> toList(List<Curso> cursos) {
        return cursos.stream()
                .map(CursoMapper::toResponse)
                .toList();
    }

}