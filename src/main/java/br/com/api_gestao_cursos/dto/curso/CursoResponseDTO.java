package br.com.api_gestao_cursos.dto.curso;

import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

/**
 * Dados de um curso cadastrado retornados pela API
 *
 * @param id identificador único do curso
 * @param nome nome do curso
 * @param cargaHoraria carga horária do curso
 * @param professor professor vinculado ao curso
 * @param planoEnsino plano de ensino vinculado ao curso
 * @param alunos alunos matriculados no curso
 */
@Schema(description = "Dados de um curso cadastrado retornados pela API")
public record CursoResponseDTO(
        Long id,

        @Schema(
                description = "Nome do curso",
                example = "Desenvolvimento de sistemas"
        )
        String nome,

        @Schema(
                description = "Carga horária do curso",
                example = "6767"
        )
        Integer cargaHoraria,

        @Schema(
                description = "Professor vinculado ao curso",
                example = "Felipe Ferraz"
        )
        ProfessorResponseDTO professor,

        @Schema(
                description = "Plano de ensino vinculado ao curso",
                example = "Fazer os alunos passarem de ano e os professores felizes"
        )
        PlanoEnsinoResponseDTO planoEnsino,

        @Schema(
                description = "Alunos matriculados no curso",
                example = "João da Silva..."
        )
        Set<AlunoResponseDTO> alunos
) {
}