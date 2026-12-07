package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.entity.Professor;

import java.util.List;

/**
 * Mapper responsável por fazer o mapeamento e conversão de entidades.
 */
public class ProfessorMapper {

    public static Professor toEntity(ProfessorRequestDTO requestDTO) {
        return Professor.builder()
                .nome(requestDTO.nome())
                .especialidade(requestDTO.especialidade())
                .build();
    }

    public static ProfessorResponseDTO toResponse(Professor professor) {
        return new ProfessorResponseDTO(
                professor.getId(),
                professor.getNome(),
                professor.getEspecialidade()
        );
    }

    public static List<ProfessorResponseDTO> toList(List<Professor> professores) {
        return professores.stream()
                .map(ProfessorMapper::toResponse)
                .toList();
    }

}