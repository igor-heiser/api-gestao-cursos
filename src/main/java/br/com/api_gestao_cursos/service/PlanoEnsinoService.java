package br.com.api_gestao_cursos.service;

import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoRequestDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.entity.PlanoEnsino;
import br.com.api_gestao_cursos.exception.RecursoNaoEncontradaException;
import br.com.api_gestao_cursos.mapper.PlanoEnsinoMapper;
import br.com.api_gestao_cursos.repository.PlanoEnsinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Responsável por aplicar as regras de negócio e operações relacionadas a entidade plano de ensino.
 */
@Service
public class PlanoEnsinoService {

    @Autowired
    private PlanoEnsinoRepository planoEnsinoRepository;

    /**
     * Cadastra um novo plano de ensino
     *
     * @param requestDTO dados recebidos do plano de ensino
     * @return retorna o plano de ensino cadastrado
     */
    public PlanoEnsinoResponseDTO cadastrar(PlanoEnsinoRequestDTO requestDTO) {
        PlanoEnsino planoEnsino = PlanoEnsinoMapper.toEntity(requestDTO);

        planoEnsinoRepository.save(planoEnsino);

        return PlanoEnsinoMapper.toResponse(planoEnsino);
    }

    /**
     * Lista os planos de ensino cadastrados com base na paginação.
     *
     * @param pageable paginação da listagem dos cursos
     * @return retorna os cursos cadastrados com base na paginação
     */
    public Page<PlanoEnsinoResponseDTO> listarTodos(Pageable pageable) {
        return planoEnsinoRepository.findAll(pageable)
                .map(PlanoEnsinoMapper::toResponse);
    }

    /**
     * Busca um plano de ensino cadastrado por meio do deu identificador único.
     *
     * @param planoEnsinoId identificador único do plano de ensino a ser buscado
     * @return retorna o plano de ensino com o identificador único informado
     */
    public PlanoEnsinoResponseDTO buscarPorId(Long planoEnsinoId) {
        PlanoEnsino planoEnsino = planoEnsinoRepository.findById(planoEnsinoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Plano de ensino não encontrado com o ID: " + planoEnsinoId));

        return PlanoEnsinoMapper.toResponse(planoEnsino);
    }

}