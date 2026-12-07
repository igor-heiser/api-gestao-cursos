package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.service.ProfessorService;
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
@RequestMapping("api/v1/professores")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ProfessorResponseDTO> cadastrar(
            @Valid
            @RequestBody
            ProfessorRequestDTO requestDTO
    ) {
        ProfessorResponseDTO professorResponseDTO = professorService.cadastrar(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{professorId}")
                .buildAndExpand(professorResponseDTO.id())
                .toUri();

        return ResponseEntity.created(location).body(professorResponseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<ProfessorResponseDTO>> listarTodos(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok().body(professorService.listarTodos(pageable));
    }

    @GetMapping("/{professorId}")
    public ResponseEntity<ProfessorResponseDTO> buscarPorId(
            @PathVariable
            Long professorId
    ) {
        return ResponseEntity.ok().body(professorService.buscarPorId(professorId));
    }
}