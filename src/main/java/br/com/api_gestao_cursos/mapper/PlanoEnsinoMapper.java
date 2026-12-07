package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoRequestDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.entity.PlanoEnsino;

import java.util.List;

public class PlanoEnsinoMapper {

    public static PlanoEnsino toEntity(PlanoEnsinoRequestDTO requestDTO) {
        return PlanoEnsino.builder()
                .descricao(requestDTO.descricao())
                .objetivos(requestDTO.objetivos())
                .build();
    }

    public static PlanoEnsinoResponseDTO toResponse(PlanoEnsino planoEnsino) {
        return new PlanoEnsinoResponseDTO(
                planoEnsino.getId(),
                planoEnsino.getDescricao(),
                planoEnsino.getObjetivos()
        );
    }

    public static List<PlanoEnsinoResponseDTO> toList(List<PlanoEnsino> planoEnsinos) {
        return planoEnsinos.stream()
                .map(PlanoEnsinoMapper::toResponse)
                .toList();
    }

}