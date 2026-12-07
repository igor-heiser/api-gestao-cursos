package br.com.api_gestao_cursos.dto.aluno;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Dados necessários para cadastrar um novo aluno no sistema.
 *
 * @param nome nome do aluno
 * @param email e-mail do aluno
 */
@Schema(description = "Dados necessários para cadastrar um novo aluno no sistema")
public record AlunoRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(
                max = 100,
                message = "O nome do aluno deve possuir até 100 caracteres"
        )
        @Schema(
                description = "Nome do aluno",
                example = "João da Silva"
        )
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "O e-mail informado é inválido")
        @Size(
                max = 150,
                message = "O e-mail do aluno deve possuir até 150 caracteres"
        )
        @Schema(
                description = "E-mail do aluno",
                example = "joao@gmail.com"
        )
        String email
) {
}