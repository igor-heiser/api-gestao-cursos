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

    public CursoResponseDTO cadastrar(CursoRequestDTO requestDTO) {
        Professor professor = professorRepository
                .findById(requestDTO.professorId())
                .orElseThrow();

        PlanoEnsino planoEnsino = planoEnsinoRepository
                .findById(requestDTO.planoEnsinoId())
                .orElseThrow();

        Curso curso = CursoMapper.toEntity(requestDTO, professor, planoEnsino);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }

    public Page<CursoResponseDTO> listarTodos(Pageable pageable) {
        return cursoRepository.findAll(pageable)
                .map(CursoMapper::toResponse);
    }

    public CursoResponseDTO buscarPorId(Long cursoId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradaException("Curso não encontrado com o ID: " + cursoId));

        return CursoMapper.toResponse(curso);
    }

    public CursoResponseDTO atualizar(Long cursoId, CursoRequestDTO requestDTO) {
        Professor professor = professorRepository
                .findById(requestDTO.professorId())
                .orElseThrow();

        PlanoEnsino planoEnsino = planoEnsinoRepository
                .findById(requestDTO.planoEnsinoId())
                .orElseThrow();

        Curso curso = cursoRepository.findById(cursoId).orElseThrow();

        curso.setNome(requestDTO.nome());
        curso.setCargaHoraria(requestDTO.cargaHoraria());
        curso.setProfessor(professor);
        curso.setPlanoEnsino(planoEnsino);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }

    public void excluir(Long cursoId) {
        Curso curso = cursoRepository.findById(cursoId).orElseThrow();

        cursoRepository.delete(curso);
    }

    public CursoResponseDTO adicionarAluno(Long cursoId, Long alunoId) {
        Curso curso = cursoRepository.findById(cursoId).orElseThrow();
        Aluno aluno = alunoRespository.findById(alunoId).orElseThrow();

        curso.getAlunos().add(aluno);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }

    public CursoResponseDTO removerAluno(Long cursoId, Long alunoId) {
        Curso curso = cursoRepository.findById(cursoId).orElseThrow();
        Aluno aluno = alunoRespository.findById(alunoId).orElseThrow();

        curso.getAlunos().remove(aluno);

        cursoRepository.save(curso);

        return CursoMapper.toResponse(curso);
    }
}