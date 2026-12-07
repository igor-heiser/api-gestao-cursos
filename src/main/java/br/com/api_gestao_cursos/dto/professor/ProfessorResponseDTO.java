package br.com.api_gestao_cursos.dto.professor;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Dados de um professor cadastrado retornados pela API.
 *
 * @param id identificador único do professor
 * @param nome nome do professor
 * @param especialidade especialidade do professor
 */
@Schema(description = "Dados de um professor cadastrado retornados pela API")
public record ProfessorResponseDTO(
        Long id,
        String nome,
        String especialidade
) {
}