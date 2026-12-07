package br.com.api_gestao_cursos.dto.aluno;

public record AlunoResponseDTO(
        Long id,
        String nome,
        String email
) {
}