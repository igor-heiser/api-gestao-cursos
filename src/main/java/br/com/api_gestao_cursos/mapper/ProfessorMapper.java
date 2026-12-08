package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.entity.Professor;

import java.util.List;

/**
 * Responsável por fazer o mapeamento e conversão do professor.
 */
public class ProfessorMapper {

    /**
     * Converte um DTO de requisição em uma entidade professor.
     *
     * @param requestDTO dados recebidos do professor
     * @return retorna a entidade professor
     */
    public static Professor toEntity(ProfessorRequestDTO requestDTO) {
        return Professor.builder()
                .nome(requestDTO.nome())
                .especialidade(requestDTO.especialidade())
                .build();
    }

    /**
     * Converte uma entidade professor em um DTO de resposta
     *
     * @param professor entidade professor que será convertida
     * @return retorna a entidade professor convertida
     */
    public static ProfessorResponseDTO toResponse(Professor professor) {
        return new ProfessorResponseDTO(
                professor.getId(),
                professor.getNome(),
                professor.getEspecialidade()
        );
    }

    /**
     * Converte uma lista de professor em uma lista de DTOs de resposta
     *
     * @param professores lista de entidades professores
     * @return retorna a lista de DTOs de resposta
     */
    public static List<ProfessorResponseDTO> toList(List<Professor> professores) {
        return professores.stream()
                .map(ProfessorMapper::toResponse)
                .toList();
    }

}