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
        Long id,
        String descricao,
        String objetivos
) {
}