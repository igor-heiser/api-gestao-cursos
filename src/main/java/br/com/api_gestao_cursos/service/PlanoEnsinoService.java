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

@Service
public class PlanoEnsinoService {

    @Autowired
    private PlanoEnsinoRepository planoEnsinoRepository;

    public PlanoEnsinoResponseDTO cadastrar(PlanoEnsinoRequestDTO requestDTO) {
        PlanoEnsino planoEnsino = PlanoEnsinoMapper.toEntity(requestDTO);

        planoEnsinoRepository.save(planoEnsino);

        return PlanoEnsinoMapper.toResponse(planoEnsino);
    }

    public Page<PlanoEnsinoResponseDTO> listarTodos(Pageable pageable) {
        return planoEnsinoRepository.findAll(pageable)
                .map(PlanoEnsinoMapper::toResponse);
    }

    public PlanoEnsinoResponseDTO buscarPorId(Long planoEnsinoId) {
        PlanoEnsino planoEnsino = planoEnsinoRepository.findById(planoEnsinoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Plano de ensino não encontrado com o ID: " + planoEnsinoId));

        return PlanoEnsinoMapper.toResponse(planoEnsino);
    }

}