package br.com.api_gestao_cursos.controller;

import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoRequestDTO;
import br.com.api_gestao_cursos.dto.planoEnsino.PlanoEnsinoResponseDTO;
import br.com.api_gestao_cursos.service.PlanoEnsinoService;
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
@RequestMapping("/api/v1/planos-ensino")
public class PlanoEnsinoController {

    @Autowired
    private PlanoEnsinoService planoEnsinoService;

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

    @GetMapping("/{planoEnsinoId}")
    public ResponseEntity<PlanoEnsinoResponseDTO> buscarPorId(
            @PathVariable
            Long planoEnsinoId
    ) {
        return ResponseEntity.ok().body(planoEnsinoService.buscarPorId(planoEnsinoId));
    }

}