package br.com.api_gestao_cursos.service;

import br.com.api_gestao_cursos.dto.aluno.AlunoRequestDTO;
import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.entity.Aluno;
import br.com.api_gestao_cursos.exception.RecursoNaoEncontradaException;
import br.com.api_gestao_cursos.mapper.AlunoMapper;
import br.com.api_gestao_cursos.repository.AlunoRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    @Autowired
    private AlunoRespository alunoRespository;

    public AlunoResponseDTO cadastrar(AlunoRequestDTO requestDTO) {
        Aluno aluno = AlunoMapper.toEntity(requestDTO);

        alunoRespository.save(aluno);

        return AlunoMapper.toResponse(aluno);
    }

    public Page<AlunoResponseDTO> listarTodos(Pageable pageable) {
        return alunoRespository.findAll(pageable)
                .map(AlunoMapper::toResponse);
    }

    public AlunoResponseDTO buscarPorId(Long alunoId) {
        Aluno aluno = alunoRespository.findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Aluno não encontrado com o ID: " + alunoId));

        return AlunoMapper.toResponse(aluno);
    }
}