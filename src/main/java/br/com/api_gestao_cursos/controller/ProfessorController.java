package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
 * Responsável pelos endpoints do gerencimento de professores.
 */
@RestController
@RequestMapping("api/v1/professores")
@Tag(
        name = "Professores",
        description = "Endpoints para o gerenciamento de professores"
)
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @Operation(
            summary = "Cadastra um professor",
            description = "Realiza o cadastro de um novo professor"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Professor cadastrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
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

    @Operation(
            summary = "Lista os professores",
            description = "Lista os professores com base na paginação"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Professores listados com sucesso"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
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

    @Operation(
            summary = "Buscar um profesor pelo seu ID",
            description = "Busca um professor pelo seu identificador único"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Professor encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Professor não encontrado"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @GetMapping("/{professorId}")
    public ResponseEntity<ProfessorResponseDTO> buscarPorId(
            @PathVariable
            Long professorId
    ) {
        return ResponseEntity.ok().body(professorService.buscarPorId(professorId));
    }
}