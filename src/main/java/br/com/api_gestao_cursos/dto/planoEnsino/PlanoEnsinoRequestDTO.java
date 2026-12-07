package br.com.api_gestao_cursos.dto.planoEnsino;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Dados necessários para cadastar um novo plano de ensino no sistema.
 *
 * @param descricao descrição do sistema
 * @param objetivos objeticos do plano de ensino
 */
@Schema(description = "Dados necessários para cadastrar um novo plano de ensino no sistema")
public record PlanoEnsinoRequestDTO(

        @NotBlank(message = "A descrição é obrigatória")
        @Size(
                max = 255,
                message = "A descrição deve possuir até 255 caracteres"
        )
        @Schema(
                description = "Descrição do plano de ensino",
                example = "Plano de ensino focado em trabalhos em grupo"
        )
        String descricao,

        @NotBlank(message = "Os objetivos são obrigatórios")
        @Size(max = 500)
        @Schema(
                description = "Objetivos do plano de ensino",
                example = "Passar os alunos de ano e os professores ficarem felizes"
        )
        String objetivos
) {
}