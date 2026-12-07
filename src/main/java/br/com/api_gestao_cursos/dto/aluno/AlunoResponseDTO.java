package br.com.api_gestao_cursos.dto.aluno;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Dados de um aluno cadastrado retornados pela API
 *
 * @param id identificador único do aluno
 * @param nome nome do aluno
 * @param email e-mail do aluno
 */
@Schema(description = "Dados de um aluno cadastrado retornados pela API")
public record AlunoResponseDTO(

        @Schema(
                description = "Identificador único do aluno",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Nome do aluno",
                example = "João da Silva"
        )
        String nome,

        @Schema(
                description = "E-mail do aluno",
                example = "joao@gmail.com"
        )
        String email
) {
}