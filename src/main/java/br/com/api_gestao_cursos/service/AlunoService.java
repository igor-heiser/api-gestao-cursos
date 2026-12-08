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

/**
 * Responsável por aplicar as regras de negócio e operações relacionadas a entidade aluno.
 */
@Service
public class AlunoService {

    @Autowired
    private AlunoRespository alunoRespository;

    /**
     * Cadastra um novo aluno
     *
     * @param requestDTO dados recebidos do aluno
     * @return retorna o aluno cadastrado
     */
    public AlunoResponseDTO cadastrar(AlunoRequestDTO requestDTO) {
        if(alunoRespository.existsByEmail(requestDTO.email())) {
            throw new RuntimeException("Aluno já cadastrado com o email: " + requestDTO.email());
        }

        Aluno aluno = AlunoMapper.toEntity(requestDTO);

        alunoRespository.save(aluno);

        return AlunoMapper.toResponse(aluno);
    }

    /**
     * Lista os alunos cadastrados com base na paginação.
     *
     * @param pageable paginação da listagem dos alunos
     * @return retorna os alunos cadastrados com base na paginação
     */
    public Page<AlunoResponseDTO> listarTodos(Pageable pageable) {
        return alunoRespository.findAll(pageable)
                .map(AlunoMapper::toResponse);
    }

    /**
     * Busca um aluno cadastrado por meio do seu identificador único.
     *
     * @param alunoId identificador único do aluno a ser buscado
     * @return retorna o aluno com o identificador único informado
     */
    public AlunoResponseDTO buscarPorId(Long alunoId) {
        Aluno aluno = alunoRespository.findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Aluno não encontrado com o ID: " + alunoId));

        return AlunoMapper.toResponse(aluno);
    }
}