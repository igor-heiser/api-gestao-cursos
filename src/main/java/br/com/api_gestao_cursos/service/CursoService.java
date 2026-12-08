package br.com.api_gestao_cursos.service;

import br.com.api_gestao_cursos.dto.curso.CursoRequestDTO;
import br.com.api_gestao_cursos.dto.curso.CursoResponseDTO;
import br.com.api_gestao_cursos.entity.Aluno;
import br.com.api_gestao_cursos.entity.Curso;
import br.com.api_gestao_cursos.entity.PlanoEnsino;
import br.com.api_gestao_cursos.entity.Professor;
import br.com.api_gestao_cursos.exception.RecursoNaoEncontradaException;
import br.com.api_gestao_cursos.mapper.CursoMapper;
import br.com.api_gestao_cursos.repository.AlunoRespository;
import br.com.api_gestao_cursos.repository.CursoRepository;
import br.com.api_gestao_cursos.repository.PlanoEnsinoRepository;
import br.com.api_gestao_cursos.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Responsável por aplicar as regras de negócio e operações relacionadas a entidade curso.
 */
@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private PlanoEnsinoRepository planoEnsinoRepository;

    @Autowired
    private AlunoRespository alunoRespository;

    /**
     * Cadastra um novo curso.
     *
     * @param requestDTO dados recebidos do curso
     * @return retorna o curso cadastrado
     */
    public CursoResponseDTO cadastrar(CursoRequestDTO requestDTO) {
        Professor professor = professorRepository
                .findById(requestDTO.professorId())
                .orElseThrow(() -> new RecursoNaoEncontradaException("Professor não encontrado com o ID: " + requestDTO.professorId()));

        PlanoEnsino planoEnsino = planoEnsinoRepository
                .findById(requestDTO.planoEnsinoId())
                .orElseThrow(() -> new RecursoNaoEncontradaException("Plano de ensino não encontrado com o ID: " + requestDTO.planoEnsinoId()));

        Curso curso = CursoMapper.toEntity(requestDTO, professor, planoEnsino);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }

    /**
     * Lista os cursos cadastrados com base na paginação.
     *
     * @param pageable paginação da listagem dos cursos
     * @return retorna os cursos cadastrados com base na paginação
     */
    public Page<CursoResponseDTO> listarTodos(Pageable pageable) {
        return cursoRepository.findAll(pageable)
                .map(CursoMapper::toResponse);
    }

    /**
     * Busca um curso cadastrado por meio do seu identificador único.
     *
     * @param cursoId identificador único do curso a ser buscado
     * @return retorna o curso com o identificador único informado
     */
    public CursoResponseDTO buscarPorId(Long cursoId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Curso não encontrado com o ID: " + cursoId));

        return CursoMapper.toResponse(curso);
    }

    /**
     * Atualiza um curso existente por meio do seu identificador único
     *
     * @param cursoId identificador único do curso a ser atualizado
     * @param requestDTO dados recebidos do curso
     * @return retorna o curso com seus dados atualizados
     */
    public CursoResponseDTO atualizar(Long cursoId, CursoRequestDTO requestDTO) {
        Professor professor = professorRepository
                .findById(requestDTO.professorId())
                .orElseThrow(() -> new RecursoNaoEncontradaException("Professor não encontrado com o ID: " + requestDTO.professorId()));

        PlanoEnsino planoEnsino = planoEnsinoRepository
                .findById(requestDTO.planoEnsinoId())
                .orElseThrow(() -> new RecursoNaoEncontradaException("Plano de ensino não encontrado com o ID: " + requestDTO.planoEnsinoId()));

        Curso curso = cursoRepository.findById(cursoId).orElseThrow();

        curso.setNome(requestDTO.nome());
        curso.setCargaHoraria(requestDTO.cargaHoraria());
        curso.setProfessor(professor);
        curso.setPlanoEnsino(planoEnsino);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }

    /**
     * Excluir um curso cadastrado por meio do seu identificador único.
     *
     * @param cursoId identificador único do curso a ser excluído
     */
    public void excluir(Long cursoId) {
        Curso curso = cursoRepository.findById(cursoId).orElseThrow();

        cursoRepository.delete(curso);
    }

    /**
     * Adiciona um aluno a um curso existente.
     *
     * @param cursoId
     * @param alunoId
     * @return
     */
    public CursoResponseDTO adicionarAluno(Long cursoId, Long alunoId) {
        Curso curso = cursoRepository
                .findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Curso não encontrado com o ID: " + cursoId));

        Aluno aluno = alunoRespository
                .findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Aluno não encontrado com o ID: " + alunoId));

        curso.getAlunos().add(aluno);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }

    /**
     * Remove um aluno adicionado em um curso.
     *
     * @param cursoId identificador único do curso que terá o aluno removido
     * @param alunoId identificador único do aluno a ser removido do curso
     * @return retorna o curso com o aluno removido
     */
    public CursoResponseDTO removerAluno(Long cursoId, Long alunoId) {
        Curso curso = cursoRepository
                .findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Curso não encontrado com o ID: " + cursoId));

        Aluno aluno = alunoRespository
                .findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Aluno não encontrado com o ID: " + alunoId));

        curso.getAlunos().remove(aluno);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }
}