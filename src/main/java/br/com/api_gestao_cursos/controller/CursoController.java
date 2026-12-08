package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.curso.CursoRequestDTO;
import br.com.api_gestao_cursos.dto.curso.CursoResponseDTO;
import br.com.api_gestao_cursos.service.CursoService;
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
 * Responsável pelos endpoints do gerencimento de cursos.
 */
@RestController
@RequestMapping("/api/v1/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @Operation(
            summary = "Cadastra um curso",
            description = "Realiza o cadastro de um novo curso"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Curso cadastrado com sucesso"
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

    @Operation(
            summary = "Lista os cursos",
            description = "Lista os cursos com base na paginação"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Cursos listados com sucesso"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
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

    @Operation(
            summary = "Buscar um curso pelo seu ID",
            description = "Busca um curso pelo seu identificador único"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Curso encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Curso não encontrado"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @GetMapping("/{cursoId}")
    public ResponseEntity<CursoResponseDTO> buscarPorId(
            @PathVariable
            Long cursoId
    ) {
        return ResponseEntity.ok().body(cursoService.buscarPorId(cursoId));
    }

    @Operation(
            summary = "Atualiza um curso",
            description = "Realiza a atualização de um novo curso"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Curso atualizado com sucesso"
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

    @Operation(
            summary = "Exclui um curso pelo seu ID",
            description = "Exclui um curso pelo seu identificador único"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Curso excluido com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Curso não encontrado"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @DeleteMapping("/{cursoId}")
    public ResponseEntity<Void> excluir(
            @PathVariable
            Long cursoId
    ) {
        cursoService.excluir(cursoId);

        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Adiciona um aluno em um curso",
            description = "Realiza a adição de um aluno em um curso"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aluno adicionado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Curso ou aluno não encontrado"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @PostMapping("/{cursoId}/alunos/{alunoId}")
    public ResponseEntity<CursoResponseDTO> adicionarAluno(
            @PathVariable
            Long cursoId,
            @PathVariable
            Long alunoId
    ) {
        return ResponseEntity.ok().body(cursoService.adicionarAluno(cursoId, alunoId));
    }

    @Operation(
            summary = "Adiciona um aluno em um curso",
            description = "Realiza a adição de um aluno em um curso"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aluno removido com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Curso ou aluno não encontrado"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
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