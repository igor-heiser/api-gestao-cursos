package br.com.api_gestao_cursos.dto.curso;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Dados necessários para cadastrar um novo curso.
 *
 * @param nome nome do curso
 * @param cargaHoraria carga horária do curso
 * @param professorId identificador único do professor vinculado ao curso
 * @param planoEnsinoId identificador único do plano de ensino vinculado ao curso
 */
@Schema(description = "Dados necessários para cadastrar um novo curso")
public record CursoRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(
                max = 100,
                message = "O nome do curso deve possuir até 100 caracteres"
        )
        @Schema(
                description = "Nome do curso",
                example = "Desenvolvimento de sistemas"
        )
        String nome,

        @NotNull(message = "A carga horária é obrigatória")
        @Size(
                max = 11,
                message = "A carga horária do curso deve possuir até 11 caracteres"
        )
        @Schema(
                description = "Carga horária do curso",
                example = "6767"
        )
        Integer cargaHoraria,

        @NotNull(message = "O ID do professor é obrigatório")
        @Schema(
                description = "Identificador único do professor vinculado ao curso",
                example = "1"
        )
        Long professorId,

        @NotNull(message = "O ID do plano de ensino é obrigatório")
        @Schema(
                description = "Identificador único do plano de ensino vinculado ao curso",
                example = "2"
        )
        Long planoEnsinoId
) {
}