package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.curso.CursoRequestDTO;
import br.com.api_gestao_cursos.dto.curso.CursoResponseDTO;
import br.com.api_gestao_cursos.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public ResponseEntity<CursoResponseDTO> cadastrar(
            @Valid
            @RequestBody
            CursoRequestDTO requestDTO
    ) {
        CursoResponseDTO cursoResponseDTO = cursoService.cadastrar(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{cursoId}")
                .buildAndExpand(cursoResponseDTO.id())
                .toUri();

        return ResponseEntity.created(location).body(cursoResponseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<CursoResponseDTO>> listarTodos(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok().body(cursoService.listarTodos(pageable));
    }

    @GetMapping("/{cursoId}")
    public ResponseEntity<CursoResponseDTO> buscarPorId(
            @PathVariable
            Long cursoId
    ) {
        return ResponseEntity.ok().body(cursoService.buscarPorId(cursoId));
    }

    @PutMapping("/{cursoId}")
    public ResponseEntity<CursoResponseDTO> atualizar(
            @PathVariable
            Long cursoId,
            @Valid
            @RequestBody
            CursoRequestDTO requestDTO
    ) {
        return ResponseEntity.ok().body(cursoService.atualizar(cursoId, requestDTO));
    }

    @DeleteMapping("/{cursoId}")
    public ResponseEntity<Void> excluir(
            @PathVariable
            Long cursoId
    ) {
        cursoService.excluir(cursoId);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{cursoId}/alunos/{alunoId}")
    public ResponseEntity<CursoResponseDTO> adicionarAluno(
            @PathVariable
            Long cursoId,
            @PathVariable
            Long alunoId
    ) {
        return ResponseEntity.ok().body(cursoService.adicionarAluno(cursoId, alunoId));
    }

    @DeleteMapping("/{cursoId}/alunos/{alunoId}")
    public ResponseEntity<Void> removerAluno(
            @PathVariable
            Long cursoId,
            @PathVariable
            Long alunoId
    ) {
        cursoService.removerAluno(cursoId, alunoId);

        return ResponseEntity.noContent().build();
    }

}