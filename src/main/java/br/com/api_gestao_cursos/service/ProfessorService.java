package br.com.api_gestao_cursos.service;

import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.entity.Professor;
import br.com.api_gestao_cursos.exception.RecursoNaoEncontradaException;
import br.com.api_gestao_cursos.mapper.ProfessorMapper;
import br.com.api_gestao_cursos.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Responsável por aplicar as regras de negócio e operações relacionadas a entidade professor.
 */
@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    /**
     * Cadastra um novo professor
     *
     * @param requestDTO dados recebidos do professor
     * @return retorna o professor cadastrado
     */
    public ProfessorResponseDTO cadastrar(ProfessorRequestDTO requestDTO) {
        Professor professor = ProfessorMapper.toEntity(requestDTO);

        professorRepository.save(professor);

        return ProfessorMapper.toResponse(professor);
    }

    /**
     * Lista os professores cadastrados com base na paginação.
     *
     * @param pageable paginação da listagem dos professores
     * @return retorna os professores cadastrados com base na paginação
     */
    public Page<ProfessorResponseDTO> listarTodos(Pageable pageable) {
        return professorRepository.findAll(pageable)
                .map(ProfessorMapper::toResponse);
    }

    /**
     * Busca um professor cadastrado por meio do seu identificador único.
     *
     * @param professorId identificador único do professor a ser buscado
     * @return retorna o professor com o identificador único informado
     */
    public ProfessorResponseDTO buscarPorId(Long professorId) {
        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Professor não encontrado com o ID: " + professorId));

        return ProfessorMapper.toResponse(professor);
    }
}