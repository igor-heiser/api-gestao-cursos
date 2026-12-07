package br.com.api_gestao_cursos.dto.curso;

public record CursoRequestDTO(
        String nome,
        Integer cargaHoraria,
        Long professorId,
        Long planoEnsinoId
) {
}