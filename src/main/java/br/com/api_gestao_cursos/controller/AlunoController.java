package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.aluno.AlunoRequestDTO;
import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.service.AlunoService;
import br.com.api_gestao_cursos.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

/**
 * Responsável pelos endpoints de gerenciamento de alunos.
 */
@RestController
@RequestMapping("/api/v1/alunos")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @Operation(
            summary = "Cadastra um aluno",
            description = "Realiza o cadastro de um novo professor"
    )
    @ApiResponses({

    })
    @PostMapping
    public ResponseEntity<AlunoResponseDTO> cadastrar(
            @Valid
            @RequestBody
            AlunoRequestDTO requestDTO
    ) {
        AlunoResponseDTO alunoResponseDTO = alunoService.cadastrar(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{alunoId}")
                .buildAndExpand(alunoResponseDTO.id())
                .toUri();

        return ResponseEntity.created(location).body(alunoResponseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<AlunoResponseDTO>> listarTodos(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok().body(alunoService.listarTodos(pageable));
    }

    @GetMapping("/{alunoId}")
    public ResponseEntity<AlunoResponseDTO> buscarPorId(
            @PathVariable
            Long alunoId
    ) {
        return ResponseEntity.ok().body(alunoService.buscarPorId(alunoId));
    }

}