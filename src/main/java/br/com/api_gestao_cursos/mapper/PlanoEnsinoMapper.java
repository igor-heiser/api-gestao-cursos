package br.com.api_gestao_cursos.mapper;

import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoRequestDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.entity.PlanoEnsino;

import java.util.List;

/**
 * Responsável por fazer o mapeamento e conversão do plano de ensino.
 */
public class PlanoEnsinoMapper {

    /**
     * Converte um DTO de requisição em uma entidade plano de ensino.
     *
     * @param requestDTO dados recebidos do plano de ensino
     * @return retorna a entidade plano de ensino
     */
    public static PlanoEnsino toEntity(PlanoEnsinoRequestDTO requestDTO) {
        return PlanoEnsino.builder()
                .descricao(requestDTO.descricao())
                .objetivos(requestDTO.objetivos())
                .build();
    }

    /**
     * Converte uma entidade plano de ensino em um DTO de resposta.
     *
     * @param planoEnsino entidade plano de ensino que será convertida
     * @return retorna a entidade plano de ensino convertida em um DTO de resposta
     */
    public static PlanoEnsinoResponseDTO toResponse(PlanoEnsino planoEnsino) {
        return new PlanoEnsinoResponseDTO(
                planoEnsino.getId(),
                planoEnsino.getDescricao(),
                planoEnsino.getObjetivos()
        );
    }

    /**
     * Converte uma lista de planos de ensino em uma lista de DTOs de resposta.
     *
     * @param planoEnsinos lista de planos de ensino
     * @return retorna a lista de DTOs de resposta
     */
    public static List<PlanoEnsinoResponseDTO> toList(List<PlanoEnsino> planoEnsinos) {
        return planoEnsinos.stream()
                .map(PlanoEnsinoMapper::toResponse)
                .toList();
    }

}