package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.aluno.AlunoRequestDTO;
import br.com.api_gestao_cursos.dto.aluno.AlunoResponseDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorRequestDTO;
import br.com.api_gestao_cursos.dto.professor.ProfessorResponseDTO;
import br.com.api_gestao_cursos.service.AlunoService;
import br.com.api_gestao_cursos.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
            @ApiResponse(
                    responseCode = "201",
                    description = "Aluno cadastrado com sucesso"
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

    @Operation(
            summary = "Lista os alunos",
            description = "Lista os alunos com base na paginação"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Alunos listados com sucesso"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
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

    @Operation(
            summary = "Buscar um aluno pelo seu ID",
            description = "Busca um aluno pelo seu identificador único"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aluno encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aluno não encontrado"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @GetMapping("/{alunoId}")
    public ResponseEntity<AlunoResponseDTO> buscarPorId(
            @PathVariable
            Long alunoId
    ) {
        return ResponseEntity.ok().body(alunoService.buscarPorId(alunoId));
    }

}