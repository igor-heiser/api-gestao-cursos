package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoRequestDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.service.PlanoEnsinoService;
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
 * Responsável pelos endpoints do gerenciamento dos planos de ensino
 */
@RestController
@RequestMapping("/api/v1/planos-ensino")
@Tag(
        name = "Planos de ensino",
        description = "Endpoints para o gerencimento dos planos de ensino"
)
public class PlanoEnsinoController {

    @Autowired
    private PlanoEnsinoService planoEnsinoService;

    @Operation(
            summary = "Cadastra um plano de ensino",
            description = "Cadastra um novo plano de ensino"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Plano de ensino cadastrado com sucesso"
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
    public ResponseEntity<PlanoEnsinoResponseDTO> cadastrar(
            @Valid
            @RequestBody
            PlanoEnsinoRequestDTO requestDTO
    ) {
        PlanoEnsinoResponseDTO planoEnsinoResponseDTO = planoEnsinoService.cadastrar(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{planoEnsinoId}")
                .buildAndExpand(planoEnsinoResponseDTO.id())
                .toUri();

        return ResponseEntity.created(location).body(planoEnsinoResponseDTO);
    }

    @Operation(
            summary = "Lista os planos de ensino",
            description = "Lista os planos de ensino com base na paginação"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Planos de ensino listados com sucesso"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @GetMapping
    public ResponseEntity<Page<PlanoEnsinoResponseDTO>> listarTodos(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok().body(planoEnsinoService.listarTodos(pageable));
    }

    @Operation(
            summary = "Buscar um plano de ensino pelo seu ID",
            description = "Busca um plano de ensino pelo seu identificador único"
    )
    @GetMapping("/{planoEnsinoId}")
    public ResponseEntity<PlanoEnsinoResponseDTO> buscarPorId(
            @PathVariable
            Long planoEnsinoId
    ) {
        return ResponseEntity.ok().body(planoEnsinoService.buscarPorId(planoEnsinoId));
    }

}