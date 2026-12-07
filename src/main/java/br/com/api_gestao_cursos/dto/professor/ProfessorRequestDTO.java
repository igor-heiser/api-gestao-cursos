package br.com.api_gestao_cursos.dto.professor;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Dados necessários para cadastrar um novo professor.
 *
 * @param nome nome do professor
 * @param especialidade especialidade do professor
 */
@Schema(description = "Dados necessários para cadastrar um novo professor")
public record ProfessorRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(
                max = 100,
                message = "O nome do professor deve possuir até 100 caracteres"
        )
        @Schema(
                description = "Nome do professor",
                example = "João Silva da Costa"
        )
        String nome,

        @NotBlank(message = "A especialidade é obrigatória")
        @Size(
                max = 100,
                message = "A especilidade do professor deve possuir até 100 caracteres"
        )
        @Schema(
                description = "Especialidade do professor",
                example = "Especilista em ensino"
        )
        String especialidade
) {
}