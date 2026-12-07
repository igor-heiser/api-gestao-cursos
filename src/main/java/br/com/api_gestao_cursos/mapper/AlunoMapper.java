package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.aluno.AlunoRequestDTO;
import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.entity.Aluno;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AlunoMapper {

    public static Aluno toEntity(AlunoRequestDTO requestDTO) {
        return Aluno.builder()
                .nome(requestDTO.nome())
                .email(requestDTO.email())
                .build();
    }

    public static AlunoResponseDTO toResponse(Aluno aluno) {
        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail()
        );
    }

    public static List<AlunoResponseDTO> toListResponse(List<Aluno> alunos) {
        return alunos.stream()
                .map(AlunoMapper::toResponse)
                .toList();
    }

    public static Set<AlunoResponseDTO> toSetResponse(Set<Aluno> alunos) {
        return alunos.stream()
                .map(AlunoMapper::toResponse)
                .collect(Collectors.toSet());
    }
}