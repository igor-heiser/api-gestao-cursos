package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.curso.CursoRequestDTO;
import br.com.api_gestao_cursos.dto.curso.CursoResponseDTO;
import br.com.api_gestao_cursos.entity.Curso;
import br.com.api_gestao_cursos.entity.PlanoEnsino;
import br.com.api_gestao_cursos.entity.Professor;

import java.util.List;

/**
 * Responsável por fazer o mapeamento e conversão do curso.
 */
public class CursoMapper {

    /**
     * Converte um DTO de requisição em uma entidade curso.
     *
     * @param requestDTO dados recebidos do curso
     * @param professor professor relacionado ao curso
     * @param planoEnsino plano de ensino relacionado ao curso
     * @return retorna a entidade curso
     */
    public static Curso toEntity(CursoRequestDTO requestDTO, Professor professor, PlanoEnsino planoEnsino) {
        return Curso.builder()
                .nome(requestDTO.nome())
                .cargaHoraria(requestDTO.cargaHoraria())
                .professor(professor)
                .planoEnsino(planoEnsino)
                .build();
    }

    /**
     * Converte uma entidade curso em um DTO de resposta.
     *
     * @param curso entidade curso que será convertida
     * @return retorna a entidade curso convertido em um DTO de resposta
     */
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

    /**
     * Converte uma lista de cursos em uma lista de DTOs.
     *
     * @param cursos lista de entidade cursos
     * @return retorna a lista de DTOs de resposta
     */
    public static List<CursoResponseDTO> toList(List<Curso> cursos) {
        return cursos.stream()
                .map(CursoMapper::toResponse)
                .toList();
    }

}