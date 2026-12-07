package br.com.api_gestao_cursos.dto.planoEnsino;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Dados de um plano de ensino cadastrado retornados pela API.
 *
 * @param id identificador único do plano de ensino
 * @param descricao descrição do plano de ensino
 * @param objetivos objetivos do plano de ensino
 */
@Schema(description = "Dados de um plano de ensino cadastrado retornados pela API")
public record PlanoEnsinoResponseDTO(

        @Schema(
                description = "Identificador único do plano de ensino",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Descrição do plano de ensino",
                example = "Plano de ensino focado em trabalhos em grupo"
        )
        String descricao,

        @Schema(
                description = "Objetivos do plano de ensino",
                example = "Passar os alunos de ano e os professores ficarem felizes"
        )
        String objetivos
) {
}