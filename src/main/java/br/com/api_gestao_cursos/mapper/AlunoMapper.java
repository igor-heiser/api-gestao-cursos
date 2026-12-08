package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.aluno.AlunoRequestDTO;
import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.entity.Aluno;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Responsável por fazer o mapeamento e conversão do aluno.
 */
public class AlunoMapper {

    /**
     * Converte um DTO de requisição em uma entidade aluno.
     *
     * @param requestDTO dados recebidos do aluno
     * @return retorna a entidade aluno
     */
    public static Aluno toEntity(AlunoRequestDTO requestDTO) {
        return Aluno.builder()
                .nome(requestDTO.nome())
                .email(requestDTO.email())
                .build();
    }

    /**
     * Converte uma entidade aluno em um DTO de resposta.
     *
     * @param aluno entidade aluno que será convertido
     * @return retorna a entidade aluno convertido em um DTO de resposta
     */
    public static AlunoResponseDTO toResponse(Aluno aluno) {
        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail()
        );
    }

    /**
     * Converte uma lista de alunos em uma lista de DTOs de resposta.
     *
     * @param alunos lista de entidades alunos
     * @return retorna a lista de DTOs de resposta
     */
    public static List<AlunoResponseDTO> toListResponse(List<Aluno> alunos) {
        return alunos.stream()
                .map(AlunoMapper::toResponse)
                .toList();
    }

    /**
     * Converte uma lista de alunos em uma lista de DTOs de resposta.
     *
     * @param alunos lista de entidades alunos
     * @return retorna a lista de DTOs de resposta
     */
    public static Set<AlunoResponseDTO> toSetResponse(Set<Aluno> alunos) {
        return alunos.stream()
                .map(AlunoMapper::toResponse)
                .collect(Collectors.toSet());
    }
}